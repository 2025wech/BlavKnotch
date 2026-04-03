\# BlavKnotch 🖤



A lightweight Android app that hides your phone's display notch with a \*\*pure black overlay\*\* — no gray, no transparency, just clean solid black.



Built specifically for \*\*Samsung Galaxy  (Android 15 / One UI 7)\*\* but works on most Android devices.



\---



\## ✨ Features



\- Pure black overlay that covers the status bar and notch area

\- Uses Android Accessibility Service to bypass Samsung's transparency restrictions

\- Automatically turns back on after unlocking the phone

\- Persistent — survives in the background without draining battery

\- Simple one-tap toggle from the app

\- No ads, no internet permission, no data collection



\---

\## 🔧 How It Works



BlavKnotch uses an \*\*Accessibility Service\*\* with `TYPE\_ACCESSIBILITY\_OVERLAY` window type. This approach was chosen because:



\- Samsung One UI forces transparency on standard `SYSTEM\_ALERT\_WINDOW` overlays

\- Accessibility overlays bypass this restriction and render true `#000000` black

\- A custom `onDraw()` with `LAYER\_TYPE\_HARDWARE` ensures GPU-accelerated pure black rendering

\- The overlay dynamically reads the status bar height from system resources so it fits perfectly on any device



\---



\## 🚀 Installation



\### Option 1: Build from source

1\. Clone the repository:

2\. Open in \*\*Android Studio\*\*

3\. Connect your Android device

4\. Click \*\*Run ▶\*\*



\### Option 2: Install APK

\- Download the latest APK from the \[Releases](https://github.com/2025wech/BlavKnotch/releases) page



\---



\## ⚙️ Setup After Installing



1\. Open the \*\*BlavKnotch\*\* app

2\. Tap \*\*"Enable Accessibility"\*\*

3\. Go to \*\*Accessibility Settings → BlavKnotch\*\* and toggle it \*\*ON\*\*

4\. Return to the app and tap \*\*"Turn On"\*\*

5\. A pure black bar will cover your notch area instantly



\---



\## 🛠️ Tech Stack



| Component | Technology |

|---|---|

| Language | Java |

| Min SDK | API 26 (Android 8.0) |

| Target SDK | API 35 (Android 15) |

| Overlay Method | AccessibilityService |

| Window Type | TYPE\_ACCESSIBILITY\_OVERLAY |

| Rendering | Hardware accelerated Canvas |



\---



\## 📋 Permissions Required



| Permission | Reason |

|---|---|

| `BIND\_ACCESSIBILITY\_SERVICE` | Required to draw the overlay above the status bar |



\---



\## 🤝 Contributing



Pull requests are welcome! If you find a bug or want to add a feature, feel free to open an issue.



\---



\## 📄 License

\---



\## 👨‍💻 Author



Made with ❤️ by \*\*2025wech\*\*

GitHub: \[@2025wech](https://github.com/2025wech)

