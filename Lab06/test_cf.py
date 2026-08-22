import subprocess
import sys
try:
    import browser_cookie3
    import requests
except ImportError:
    subprocess.check_call([sys.executable, "-m", "pip", "install", "--user", "browser-cookie3", "requests"])
    import browser_cookie3
    import requests

cj = browser_cookie3.chrome()
headers = {
    'User-Agent': 'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36'
}
r = requests.get("https://codeforces.com/gym/710626/submit", cookies=cj, headers=headers)
if "Choose File" in r.text or "sourceCodeTextarea" in r.text:
    print("SUCCESS")
elif "cloudflare" in r.text.lower() or "verifying you are human" in r.text.lower():
    print("CLOUDFLARE_BLOCKED")
else:
    print("UNKNOWN")
    print(r.text[:200])
