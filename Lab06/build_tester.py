import os
import base64

files_to_include = ["A.java", "B.java", "C.java", "D.java", "E.java", "F.java", "H.java", "I.java"]

source_dict = {}
for f in files_to_include:
    if os.path.exists(f):
        letter = f.split('.')[0]
        with open(f, 'r') as fp:
            source_dict[letter] = fp.read()

template = """#!/usr/bin/env python3
import subprocess
import time
import sys
import base64

GYM_ID = "710626"
SUBMIT_URL = f"https://codeforces.com/gym/{GYM_ID}/submit"
STATUS_URL = f"https://codeforces.com/gym/{GYM_ID}/my"
JAVA_LANG_VALUE = "36"

# Base64 encoded Java files
SOLUTIONS = {solutions_dict}

def chrome_js(js_code):
    escaped = js_code.replace("\\\\", "\\\\\\\\").replace('"', '\\\\"').replace("\\n", "\\\\n")
    script = f'tell application "Google Chrome" to execute active tab of front window javascript "{{escaped}}"'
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
        set URL of active tab of front window to "{{url}}"
    end tell
    '''
    subprocess.run(["osascript", "-e", script], capture_output=True, text=True, timeout=10)

def submit_one(problem_letter, source_code):
    print(f"  [{problem_letter}] → loading", end="")
    sys.stdout.flush()
    
    b64_code = base64.b64encode(source_code.encode('utf-8')).decode('utf-8')
    chrome_navigate(SUBMIT_URL)
    time.sleep(4)

    url = chrome_js("window.location.href")
    if "/enter" in url:
        print(" → FAILED (Not logged into Codeforces in Chrome!)")
        return False

    is_editor_on = chrome_js("document.getElementById('toggleEditorCheckbox') ? (!document.getElementById('toggleEditorCheckbox').checked).toString() : 'false'")
    if is_editor_on == "true":
        print(" → turning off editor", end="")
        sys.stdout.flush()
        chrome_js("document.getElementById('toggleEditorCheckbox').click()")
        time.sleep(5)
        
    print(" → submitting", end="")
    sys.stdout.flush()
    
    js_submit = f'''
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
    '''
    
    chrome_js(js_submit)
    
    for _ in range(3):
        time.sleep(5)
        page_text = chrome_js("document.body.innerText.substring(0, 1000)")
        if "You are submitting too often" in page_text:
            print(" → RATE LIMITED, waiting 10s...", end="")
            sys.stdout.flush()
            time.sleep(10)
            chrome_js(js_submit)
            continue
        if "You have submitted exactly the same code before" in page_text:
            print(" → DUPLICATE")
            return True
        if "Source should satisfy regex" in page_text:
            print(" → FAILED (Codeforces rejected)")
            return False
        print(" → OK!")
        return True
    print(" → UNKNOWN")
    return True

def main():
    print("\\n==================================================")
    print("  Codeforces Auto-Submitter (One-Click Edition)")
    print(f"  Gym: https://codeforces.com/gym/{GYM_ID}")
    print("==================================================\\n")

    if chrome_js("1+1") in ["ERROR_APPLE_EVENTS_BLOCKED", ""]:
        print("!" * 60)
        print("  CHROME IS BLOCKING AUTOMATION!")
        print("  Please manually enable in Chrome:")
        print("  View → Developer → Allow JavaScript from Apple Events")
        print("!" * 60)
        return

    print(f"  {len(SOLUTIONS)} solutions loaded.\\n")
    ok = 0
    for letter, code in sorted(SOLUTIONS.items()):
        if submit_one(letter, base64.b64decode(code).decode('utf-8')):
            ok += 1
        time.sleep(2)
        
    chrome_navigate(STATUS_URL)
    print(f"\\n==================================================")
    print(f"  Done! Submitted {ok}/{len(SOLUTIONS)} solutions.")
    print("==================================================\\n")

if __name__ == "__main__":
    main()
"""

# Base64 encode the sources so they don't break the python script literal
b64_solutions = {k: base64.b64encode(v.encode('utf-8')).decode('utf-8') for k, v in source_dict.items()}

with open('lab_tester.py', 'w') as f:
    f.write(template.replace('{solutions_dict}', repr(b64_solutions)))

