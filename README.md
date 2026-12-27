# SpecWise – Smart Laptop Comparison & Recommendation System

A Java Swing desktop application for comparing laptops and getting tailored recommendations based on hardware specifications.

## Demo

- [Watch / View Demo Video (`Demo/Sample.mp4`)](./Demo/Sample.mp4)
- [Download Raw Video (`Sample.mp4`)](https://github.com/harshithgowlikar577-hub/Javaminiproject/raw/main/Demo/Sample.mp4)

> **Tip:** To display an inline video player directly inside this README on GitHub, edit `README.md` in the GitHub web UI and drag-and-drop `Sample.mp4` into the editor (GitHub automatically converts uploaded videos into an embedded player).

## Project Structure

```text
src/
├── main/
│   └── Main.java                   # Application entry point
├── models/
│   └── Laptop.java                 # Laptop data model
├── data/
│   └── HardwareDatabase.java       # Built-in laptop hardware dataset
├── engines/
│   ├── ComparisonEngine.java       # Side-by-side comparison logic
│   └── RecommendationEngine.java   # Recommendation scoring engine
└── ui/
    ├── SpecWiseGUI.java            # Main Swing GUI window
    └── ResultsFrame.java           # Results display window
```

## How to Run

Make sure you have a JDK installed (`javac` and `java` available on your `PATH`).

### Windows (PowerShell)

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -d bin $files
java -cp bin main.Main
```

### macOS / Linux

```bash
javac -d bin $(find src -name "*.java")
java -cp bin main.Main
```
