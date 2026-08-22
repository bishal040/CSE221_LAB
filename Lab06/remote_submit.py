#!/usr/bin/env python3
"""
Remote Auto-Submitter for Codeforces
Downloads Java files directly from a GitHub repo and submits them via Chrome AppleScript.
"""

import urllib.request
import subprocess
import time
import sys
import base64

# ============================================================================
# TODO: UPDATE THESE VARIABLES BEFORE UPLOADING TO GITHUB
# ============================================================================
GYM_ID = "710626" 

# Replace YOUR_USERNAME and YOUR_REPO with your actual GitHub details.
# Make sure the branch name is correct (usually 'main' or 'master').
# This URL should point to the raw folder containing your .java files.
REPO_RAW_BASE_URL = "https://raw.githubusercontent.com/YOUR_USERNAME/YOUR_REPO/main/Lab06"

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
# ============================================================================

SUBMIT_URL = f"https://codeforces.com/gym/{GYM_ID}/submit"
STATUS_URL = f"https://codeforces.com/gym/{GYM_ID}/my"
JAVA_LANG_VALUE = "36"  # Java 8

def chrome_js(js_code):
    escaped = js_code.replace("\\", "\\\\").replace('"', '\\"').replace("\n", "\\n")
    script = f'tell application "Google Chrome" to execute active tab of front window javascript "{escaped}"'
    r = subprocess.run(["osascript", "-e", script], capture_output=True, text=True, timeout=30)
    if "Allow JavaScript from Apple Events" in r.stderr:
        return "ERROR_APPLE_EVENTS_BLOCKED"
    return r.stdout.strip()

def chrome_navigate(url):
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

def submit_one(problem_letter, source_code):
    print(f"  [{problem_letter}] ", end="")
    sys.stdout.flush()

    b64_code = base64.b64encode(source_code.encode('utf-8')).decode('utf-8')

    print("→ loading ", end="")
    sys.stdout.flush()
    
    chrome_navigate(SUBMIT_URL)
    time.sleep(4)

    url = chrome_js("window.location.href")
    if "/enter" in url:
        print("→ FAILED (Not logged into Codeforces in this Chrome window!)")
        return False

    is_editor_on = chrome_js("document.getElementById('toggleEditorCheckbox') ? (!document.getElementById('toggleEditorCheckbox').checked).toString() : 'false'")
    if is_editor_on == "true":
        print("→ turning off editor ", end="")
        sys.stdout.flush()
        chrome_js("document.getElementById('toggleEditorCheckbox').click()")
        time.sleep(5)
        
    print("→ filling form ", end="")
    sys.stdout.flush()
    
    js_submit = f"""
    (function() {{
        var ps = document.querySelector('select[name="submittedProblemIndex"]');
        if (ps) {{
            for (var i = 0; i < ps.options.length; i++) {{
                var txt = ps.options[i].text.trim().toUpperCase();
                var val = ps.options[i].value.trim().toUpperCase();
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
    
    print("→ submitting ", end="")
    sys.stdout.flush()
    chrome_js(js_submit)
    
    for _ in range(3):
        time.sleep(5)
        page_text = chrome_js("document.body.innerText.substring(0, 1000)")
        
        if "You are submitting too often" in page_text:
            print("→ RATE LIMITED, waiting 10s ", end="")
            sys.stdout.flush()
            time.sleep(10)
            chrome_js(js_submit)
            continue
            
        if "You have submitted exactly the same code before" in page_text:
            print("→ DUPLICATE")
            return True
            
        if "Source should satisfy regex" in page_text:
            print("→ FAILED (Codeforces rejected the file)")
            return False
            
        print("→ OK!")
        return True
        
    print("→ UNKNOWN STATE")
    return True

def main():
    print("==================================================")
    print("  Codeforces Auto-Submitter (Remote Fetch Mode)")
    print(f"  Gym: https://codeforces.com/gym/{GYM_ID}")
    print("==================================================")

    check = subprocess.run(["pgrep", "-x", "Google Chrome"], capture_output=True)
    if check.returncode != 0:
        print("  [!] Chrome is not running. Please open Chrome first.")
        return

    res = chrome_js("1+1")
    if res == "ERROR_APPLE_EVENTS_BLOCKED" or res == "":
        print("\nCHROME IS BLOCKING AUTOMATION FOR SECURITY REASONS!")
        print("Please enable 'View' -> 'Developer' -> 'Allow JavaScript from Apple Events' in Chrome's menu bar.\n")
        return

    print(f"\nFetching Java solutions from GitHub repo...\n")
    ok = 0
    for letter, fname in PROBLEMS:
        file_url = f"{REPO_RAW_BASE_URL}/{fname}"
        try:
            req = urllib.request.Request(file_url, headers={'User-Agent': 'Mozilla/5.0'})
            with urllib.request.urlopen(req) as response:
                source_code = response.read().decode('utf-8')
            
            if submit_one(letter, source_code):
                ok += 1
            else:
                time.sleep(2)
        except urllib.error.HTTPError as e:
            print(f"  [{letter}] {fname} → FAILED to download (HTTP {e.code}). Check REPO_RAW_BASE_URL in the script.")
        except Exception as e:
            print(f"  [{letter}] {fname} → FAILED to download: {e}")

    chrome_navigate(STATUS_URL)
    print(f"\n==================================================")
    print(f"  Done! Submitted {ok}/{len(PROBLEMS)} solutions.")
    print(f"==================================================")

if __name__ == "__main__":
    main()
