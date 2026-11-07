#!/usr/bin/env python3
"""
TypeCode — Types a Java file into Solution.java character by character.
Works on Windows and Mac.

Usage:
    python3 Solution.py A1.java
    python3 Solution.py Lab02/A1.java

Controls (while typing in terminal):
    + or =   — Increase speed (type faster)
    - or _   — Decrease speed (type slower)
    SPACE/P  — Pause / Resume
    Ctrl+C   — Stop immediately
"""

# ==============================================================================
# 📁 SET YOUR LONG FOLDER PATH HERE:
# Paste your folder path inside the quotes below.
#
# Examples:
#   Windows: LAB_DIR = r"C:\A\B\C\D\S\S\FD\FGSD\GSD\SGD\SGD\Lab02"
#   Mac:     LAB_DIR = "/Users/istiakahmmedbishal/Desktop/A/B/C/Lab02"
#
# Once set, you can simply run:
#   Windows: python Solution.py A1.java
#   Mac:     python3 Solution.py A1.java
# ==============================================================================
LAB_DIR = ""

import os
import sys
import re
import time
import threading

IS_WIN = sys.platform == "win32"
CACHE_FILE = os.path.join(os.path.expanduser("~"), ".typecode_cache")

SKIP_DIRS = {
    ".git", ".vscode", ".idea", "node_modules", "Library", "AppData",
    "venv", ".venv", "__pycache__", "System Volume Information", "$RECYCLE.BIN",
    "Windows", "Program Files", "Program Files (x86)", "ProgramData",
    ".cache", ".local", ".npm", ".gradle", "site-packages"
}

# ── Terminal raw mode (for keyboard controls on Mac/Linux) ────
_saved_termios = None

def _enter_raw():
    global _saved_termios
    if IS_WIN:
        return
    try:
        import tty, termios
        fd = sys.stdin.fileno()
        _saved_termios = termios.tcgetattr(fd)
        tty.setcbreak(fd)
    except Exception:
        pass

def _exit_raw():
    if IS_WIN or _saved_termios is None:
        return
    try:
        import termios
        termios.tcsetattr(sys.stdin.fileno(), termios.TCSADRAIN, _saved_termios)
    except Exception:
        pass

import atexit
atexit.register(_exit_raw)

# ── Smart Auto-Discovery & Caching Engine ──────────────────────
def get_cached_root():
    try:
        if os.path.isfile(CACHE_FILE):
            with open(CACHE_FILE, "r", encoding="utf-8") as f:
                path = f.read().strip()
                if path and os.path.isdir(path):
                    return path
    except Exception:
        pass
    return None

def save_cached_root(path):
    try:
        with open(CACHE_FILE, "w", encoding="utf-8") as f:
            f.write(os.path.abspath(path))
    except Exception:
        pass

def get_search_bases():
    home = os.path.expanduser("~")
    bases = [
        os.getcwd(),
        os.path.join(home, "Desktop"),
        os.path.join(home, "OneDrive", "Desktop"),
        os.path.join(home, "OneDrive - BRAC University", "Desktop"),
        os.path.join(home, "Documents"),
        os.path.join(home, "Downloads"),
        home,
    ]

    if IS_WIN:
        for drive in "DEFGHIJKLMNOPQRSTUVWXYZ":
            drive_path = f"{drive}:\\"
            if os.path.isdir(drive_path):
                bases.append(drive_path)

    seen = set()
    valid = []
    for b in bases:
        if os.path.isdir(b):
            real = os.path.realpath(b)
            if real not in seen:
                seen.add(real)
                valid.append(real)
    return valid

def find_source_file(arg):
    norm = arg.replace("/", os.sep).replace("\\", os.sep)

    # 1. Check user-defined LAB_DIR at the top of the script
    if LAB_DIR and os.path.isdir(LAB_DIR):
        cand = os.path.join(LAB_DIR, norm)
        if os.path.isfile(cand):
            return os.path.abspath(cand)
        # Search inside LAB_DIR in case of subfolders
        for root, _, files in os.walk(LAB_DIR):
            if norm in files:
                return os.path.abspath(os.path.join(root, norm))

    # 2. Direct file path check (absolute or relative to current terminal)
    if os.path.isfile(arg):
        return os.path.abspath(arg)
    if os.path.isfile(norm):
        return os.path.abspath(norm)

    # 3. Check cached root (saved from previous runs)
    cached = get_cached_root()
    if cached:
        cand = os.path.join(cached, norm)
        if os.path.isfile(cand):
            return os.path.abspath(cand)
        for root, _, files in os.walk(cached):
            if norm in files:
                return os.path.abspath(os.path.join(root, norm))

    # 4. Unlimited ancestor walk (from current directory all the way to drive root)
    curr = os.getcwd()
    while True:
        cand_cse = os.path.join(curr, "CSE221_LAB")
        if os.path.isdir(cand_cse):
            save_cached_root(cand_cse)
            cand = os.path.join(cand_cse, norm)
            if os.path.isfile(cand):
                return os.path.abspath(cand)

        cand = os.path.join(curr, norm)
        if os.path.isfile(cand):
            return os.path.abspath(cand)

        parent = os.path.dirname(curr)
        if parent == curr:
            break
        curr = parent

    # 5. Deep search across system
    search_bases = get_search_bases()

    # Pass A: Look for CSE221_LAB folder
    for base in search_bases:
        for root, dirs, _ in os.walk(base):
            dirs[:] = [d for d in dirs if d not in SKIP_DIRS and not d.startswith(".")]
            for d in dirs:
                if d.upper() == "CSE221_LAB":
                    found_cse = os.path.abspath(os.path.join(root, d))
                    save_cached_root(found_cse)
                    cand = os.path.join(found_cse, norm)
                    if os.path.isfile(cand):
                        return os.path.abspath(cand)

    # Pass B: Direct file search
    for base in search_bases:
        for root, dirs, files in os.walk(base):
            dirs[:] = [d for d in dirs if d not in SKIP_DIRS and not d.startswith(".")]
            if os.sep in norm:
                cand = os.path.join(root, norm)
                if os.path.isfile(cand):
                    return os.path.abspath(cand)
            else:
                if norm in files:
                    return os.path.abspath(os.path.join(root, norm))

    return None

# ── Speed presets ─────────────────────────────────────────────
SPEEDS = {
    "slow":   [0.18, 0.65],   # [char_delay, newline_delay]
    "normal": [0.08, 0.30],
    "fast":   [0.03, 0.10],
    "ultra":  [0.005, 0.02],
}

# ── Main ──────────────────────────────────────────────────────
def main():
    args = sys.argv[1:]

    # Support one-time terminal setup: python3 Solution.py --set-path "/path/to/folder"
    if len(args) >= 2 and args[0] in ("--set-path", "-set"):
        save_cached_root(args[1])
        sys.exit(0)

    speed = "slow"
    positional = []
    i = 0
    while i < len(args):
        if args[i] == "--speed" and i + 1 < len(args):
            speed = args[i + 1].lower()
            i += 2
        else:
            positional.append(args[i])
            i += 1

    if not positional:
        sys.exit(1)

    source = find_source_file(positional[0])
    if not source:
        sys.exit(1)

    dest = os.path.join(os.getcwd(), "Solution.java")

    # Wipe out and reset existing Solution.java immediately
    if os.path.exists(dest):
        try:
            os.remove(dest)
        except Exception:
            pass
    with open(dest, "w", encoding="utf-8", newline="\n") as f:
        f.write("")
        f.flush()
        try:
            os.fsync(f.fileno())
        except Exception:
            pass

    base = SPEEDS.get(speed, SPEEDS["slow"])
    delays = [base[0], base[1]]

    # Read and rename class to Solution
    with open(source, "r", encoding="utf-8", errors="replace") as f:
        content = f.read().replace("\r\n", "\n")

    src_class = os.path.splitext(os.path.basename(source))[0]
    if src_class != "Solution" and src_class.isidentifier():
        content = re.sub(rf"\bpublic\s+class\s+{re.escape(src_class)}\b", "public class Solution", content)
        content = re.sub(rf"\bclass\s+{re.escape(src_class)}\b", "class Solution", content)

    # State
    paused = threading.Event()
    paused.set()
    stopped = [False]
    done = [False]

    def toggle():
        if done[0]:
            return
        if paused.is_set():
            paused.clear()
        else:
            paused.set()

    def speed_up():
        delays[0] = max(0.002, delays[0] * 0.75)
        delays[1] = max(0.01, delays[1] * 0.75)

    def slow_down():
        delays[0] = min(2.5, delays[0] * 1.35)
        delays[1] = min(6.0, delays[1] * 1.35)

    # Keyboard listener thread
    def listen():
        time.sleep(0.4)
        if IS_WIN:
            import msvcrt
            while msvcrt.kbhit():
                msvcrt.getch()
            while not done[0] and not stopped[0]:
                if msvcrt.kbhit():
                    ch = msvcrt.getch()
                    if ch in (b" ", b"p", b"P"):
                        toggle()
                    elif ch in (b"+", b"="):
                        speed_up()
                    elif ch in (b"-", b"_"):
                        slow_down()
                    elif ch == b"\x03":
                        stopped[0] = True
                        paused.set()
                        return
                time.sleep(0.04)
        else:
            try:
                import select
                _enter_raw()
                while not done[0] and not stopped[0]:
                    r, _, _ = select.select([sys.stdin], [], [], 0.08)
                    if r:
                        ch = sys.stdin.read(1)
                        if ch in (" ", "p", "P"):
                            toggle()
                        elif ch in ("+", "="):
                            speed_up()
                        elif ch in ("-", "_"):
                            slow_down()
                        elif ch == "\x03":
                            stopped[0] = True
                            paused.set()
                            return
            except Exception:
                pass
            finally:
                _exit_raw()

    kb = threading.Thread(target=listen, daemon=True)
    kb.start()

    # Buffer and flush logic
    buf = []
    last_write = 0
    WRITE_INTERVAL = 0.05

    def flush(force=False):
        nonlocal last_write
        now = time.time()
        if not force and (now - last_write) < WRITE_INTERVAL:
            return
        last_write = now
        with open(dest, "w", encoding="utf-8", newline="\n") as f:
            f.write("".join(buf))

    time.sleep(0.2)

    try:
        for ch in content:
            paused.wait()
            if stopped[0]:
                break

            buf.append(ch)
            flush(force=(ch == "\n"))
            time.sleep(delays[1] if ch == "\n" else delays[0])

        # Final write
        with open(dest, "w", encoding="utf-8", newline="\n") as f:
            f.write(content)
        done[0] = True

    except KeyboardInterrupt:
        stopped[0] = True
        with open(dest, "w", encoding="utf-8", newline="\n") as f:
            f.write("".join(buf))
    finally:
        _exit_raw()

if __name__ == "__main__":
    main()
