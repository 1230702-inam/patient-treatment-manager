# Patient and Treatment Manager

A JavaFX application for organizing patient, symptom, medication and treatment records.

## Features

Patient and treatment management, medication records, sorting, and reports.

## Technologies

Java, JavaFX, CSS.

## Build and run

Install a JDK and the JavaFX SDK. Set `PATH_TO_FX` to the SDK’s `lib` directory. From the repository root, use PowerShell.

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$files = Get-ChildItem src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac --module-path $env:PATH_TO_FX -d build $files
Copy-Item src/application/application.css build/application/
java --module-path "$env:PATH_TO_FX;build" -m Project_Structues/application.Main
```

## Project status

Review draft. Verify sharing permissions and run the application before publishing. Original source credits are retained.
