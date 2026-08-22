#!/usr/bin/env python3
"""
Auto-submit all solutions to Codeforces Gym 710626.
Controls the REAL Chrome browser — no login, no Selenium, no Cloudflare blocks.

Usage: python3 submit_all.py
"""

import subprocess
import time
import os
import sys

GYM_ID = "710626"
SUBMIT_URL = f"https://codeforces.com/gym/{GYM_ID}/submit"
STATUS_URL = f"https://codeforces.com/gym/{GYM_ID}/my"
LAB_DIR = os.path.dirname(os.path.abspath(__file__))

PROBLEMS = [
    ("A", "A.java"),
    ("B", "B.java"),
    ("C", "C.java"),
    ("D", "D.java"),
    ("E", "E.java"),
    ("F", "F.java"),
    ("H", "H.java"),
    ("I", "I.java"),
]

JAVA_LANG_VALUE = "36"  # Java 8


def chrome_js(js_code):
    """Execute JavaScript in Chrome's active tab via AppleScript."""
    escaped = js_code.replace("\\", "\\\\").replace('"', '\\"').replace("\n", "\\n")
    script = f'tell application "Google Chrome" to execute active tab of front window javascript "{escaped}"'
    r = subprocess.run(["osascript", "-e", script], capture_output=True, text=True, timeout=30)
    
    # If standard error has the known Apple Events block message
    if "Allow JavaScript from Apple Events" in r.stderr:
        return "ERROR_APPLE_EVENTS_BLOCKED"
        
    return r.stdout.strip()


def chrome_navigate(url):
    """Navigate Chrome to a URL."""
    script = f'''
    tell application "Google Chrome"
        activate
        if (count of windows) is 0 then
            make new window
        end if
        set URL of active tab of front window to "{url}"
    end tell
    '''
    subprocess.run(["osascript", "-e", script], capture_output=True, text=True, timeout=10)


def submit_one(problem_letter, filepath):
    print(f"  [{problem_letter}] {os.path.basename(filepath)} ", end="")
    sys.stdout.flush()

    with open(filepath, "r") as f:
        source_code = f.read()

    import base64
    b64_code = base64.b64encode(source_code.encode('utf-8')).decode('utf-8')

    print("→ loading", end="")
    sys.stdout.flush()
    
    chrome_navigate(SUBMIT_URL)
    time.sleep(4)

    # Check if logged in
    url = chrome_js("window.location.href")
    if "/enter" in url:
        print(" → FAILED (Not logged into Codeforces in this Chrome window!)")
        return False

    is_editor_on = chrome_js("document.getElementById('toggleEditorCheckbox') ? (!document.getElementById('toggleEditorCheckbox').checked).toString() : 'false'")
    if is_editor_on == "true":
        print(" → turning off editor", end="")
        sys.stdout.flush()
        chrome_js("document.getElementById('toggleEditorCheckbox').click()")
        time.sleep(5) # Wait for page reload
        
    print(" → filling form", end="")
    sys.stdout.flush()
    
    js_submit = f"""
    (function() {{
        var ps = document.querySelector('select[name="submittedProblemIndex"]');
        if (ps) {{
            for (var i = 0; i < ps.options.length; i++) {{
                var txt = ps.options[i].text.trim().toUpperCase();
                var val = ps.options[i].value.trim().toUpperCase();
                // Match "A", "A - Name", "A. Name", or just value "A". Do NOT match "CHOOSE PROBLEM"!
                if (txt === '{problem_letter}' || txt.startsWith('{problem_letter} -') || txt.startsWith('{problem_letter} .') || val === '{problem_letter}') {{
                    ps.value = ps.options[i].value;
                    ps.dispatchEvent(new Event('change', {{bubbles: true}}));
                    break;
                }}
            }}
        }}
        
        var ls = document.querySelector('select[name="programTypeId"]');
        if (ls) {{
            ls.value = '{JAVA_LANG_VALUE}';
            if (ls.value !== '{JAVA_LANG_VALUE}') {{
                for (var i = 0; i < ls.options.length; i++) {{
                    if (ls.options[i].text.toLowerCase().includes('java')) {{
                        ls.value = ls.options[i].value;
                        break;
                    }}
                }}
            }}
            ls.dispatchEvent(new Event('change', {{bubbles: true}}));
        }}
        
        var ta = document.getElementById('sourceCodeTextarea');
        if (ta) {{
            ta.value = decodeURIComponent(escape(window.atob('{b64_code}')));
            ta.dispatchEvent(new Event('input', {{bubbles: true}}));
            ta.dispatchEvent(new Event('change', {{bubbles: true}}));
        }}
        
        var btn = document.querySelector('input.submit[type="submit"]');
        if (btn) btn.click();
        
        return "OK";
    }})();
    """
    
    print(" → submitting", end="")
    sys.stdout.flush()
    chrome_js(js_submit)
    
    # Wait for submission to process and check for rate limit
    for _ in range(3):
        time.sleep(5)
        page_text = chrome_js("document.body.innerText.substring(0, 1000)")
        
        if "You are submitting too often" in page_text:
            print(" → RATE LIMITED, waiting 10s and retrying", end="")
            sys.stdout.flush()
            time.sleep(10)
            chrome_js(js_submit)
            continue
            
        if "You have submitted exactly the same code before" in page_text:
            print(" → DUPLICATE")
            return True
            
        if "Source should satisfy regex" in page_text:
            print(" → FAILED (Codeforces rejected the file)")
            return False
            
        print(" → OK!")
        return True
        
    print(" → UNKNOWN STATE")
    return True


def check_permissions():
    """Verify that macOS allows us to run JS in Chrome."""
    res = chrome_js("1+1")
    if res == "ERROR_APPLE_EVENTS_BLOCKED" or res == "":
        print("\n" + "!" * 60)
        print("  CHROME IS BLOCKING AUTOMATION FOR SECURITY REASONS!")
        print("!" * 60)
        print("\n  Because of macOS security, I cannot click this menu for you.")
        print("  You MUST do this manually in Chrome (takes 2 seconds):")
        print("\n  1. Look at the very top of your Mac screen (the menu bar).")
        print("  2. Click 'View'.")
        print("  3. Hover over 'Developer'.")
        print("  4. Click 'Allow JavaScript from Apple Events'.")
        print("     (It will ask for your Mac password to confirm).")
        print("\n  Once you do this, run the script again and it will submit instantly!")
        print("  " + "-" * 58 + "\n")
        return False
    return True


def main():
    print()
    print("=" * 50)
    print("  Codeforces Auto-Submitter (Cloudflare Bypass)")
    print(f"  Gym: https://codeforces.com/gym/{GYM_ID}")
    print("=" * 50)
    print()

    check = subprocess.run(["pgrep", "-x", "Google Chrome"], capture_output=True)
    if check.returncode != 0:
        print("  [!] Chrome is not running. Please open Chrome first.")
        return

    if not check_permissions():
        return

    available = []
    for letter, fname in PROBLEMS:
        fpath = os.path.join(LAB_DIR, fname)
        if os.path.isfile(fpath):
            available.append((letter, fpath))

    if not available:
        print("  [!] No solution files found!")
        return

    print(f"  {len(available)} solutions ready.\n")
    print("  Submitting...\n")
    sys.stdout.flush()

    ok = 0
    for letter, fpath in available:
        if submit_one(letter, fpath):
            ok += 1
        else:
            print(f"  [!] Skipping {letter} due to error.")
            # We don't break anymore, we try the next ones!
            time.sleep(2)

    chrome_navigate(STATUS_URL)

    print(f"\n{'=' * 50}")
    print(f"  Done! Submitted {ok}/{len(available)} solutions.")
    print(f"{'=' * 50}\n")


if __name__ == "__main__":
    main()
