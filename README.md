# Java Desktop Automation Tool (Robot API)

A lightweight Java desktop automation tool built using the **Java Robot API**, designed to automate repetitive tasks such as mouse movement, mouse clicks, and keyboard shortcuts.

The application reads commands from a `.txt` file and executes them step-by-step, allowing users to create simple automation scripts without modifying the source code.

---

## Features

- Mouse movement to specific screen coordinates
- Left mouse click automation
- Keyboard shortcut automation:
  - CTRL + A
  - CTRL + C
  - CTRL + V
  - CTRL + S
  - ALT + F4
- Configurable automation through external command files
- Cross-platform support (Windows / macOS / Linux) *(depending on system permissions)*

---

## Project Structure

src/
└── automation/
├── Main.java
├── AppConfig.java
├── CommandExecutor.java
├── MouseController.java
└── KeyboardController.java

config.properties
commands.txt

---

## Requirements

- Java 8+ (recommended Java 11 or newer)
- Any IDE (IntelliJ IDEA / Eclipse / NetBeans) or terminal

---

## How It Works

The program reads automation commands from `commands.txt` and executes them in order.

Example commands:

- `WAIT 1000` → wait 1 second
- `MOVE 400 500` → move mouse to coordinates (400, 500)
- `CLICK` → left click
- `CTRL_C` → press CTRL+C
- `ALT_F4` → close active window

---

## Setup

### 1. Clone repository

```bash
git clone https://github.com/lemonia28/java-desktop-automation-tool.git
cd java-desktop-automation-tool

## Notes & Safety

⚠️ **This project controls your mouse and keyboard.**

- Make sure to test with safe applications (Notepad, browser, etc.)
- Always use delays (`WAIT`) between actions
- Incorrect coordinates may cause unexpected clicks

This tool is intended for **productivity automation** and **accessibility scripting**, not for malicious use.

---

## Possible Improvements

- Add support for typing custom text commands
- Add multi-click and right-click support
- Add GUI interface for easier automation creation
- Add logging and execution report
- Add screenshot-based click targeting (OpenCV)

---

## Author

Created by **Monika Wolniewicz**

---

## License

This project is open-source and available under the MIT License.