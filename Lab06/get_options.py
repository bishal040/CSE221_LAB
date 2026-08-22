import subprocess
import time
def chrome_js(js_code):
    escaped = js_code.replace("\\", "\\\\").replace('"', '\\"').replace("\n", "\\n")
    script = f'tell application "Google Chrome" to execute active tab of front window javascript "{escaped}"'
    r = subprocess.run(["osascript", "-e", script], capture_output=True, text=True)
    return r.stdout.strip()

subprocess.run(["osascript", "-e", 'tell application "Google Chrome" to set URL of active tab of front window to "https://codeforces.com/gym/710626/submit"'])
time.sleep(3)
print(chrome_js("Array.from(document.querySelectorAll('select[name=\"submittedProblemIndex\"] option')).map(o => o.text).join(' | ')"))
