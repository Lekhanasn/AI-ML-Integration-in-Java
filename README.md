# AI/ML Integration in Java - Employee Attrition Prediction

A self-contained Java 24 project that demonstrates an end-to-end ML workflow without external libraries or Maven.

## Features
- CSV dataset loading
- Train/test split
- Standardization (feature scaling)
- K-Nearest Neighbors (KNN) classifier implemented in Java
- Accuracy and confusion matrix
- Swing GUI for live employee attrition prediction

## Run in VS Code PowerShell
From the project root:

```powershell
Remove-Item -ErrorAction SilentlyContinue .\src\*.class
javac -d out .\src\*.java
java -cp out Main
```

The GUI opens after the model is trained.

## Input encoding
- Overtime: No = 0, Yes = 1
- Job Satisfaction: 1 to 4
- Attrition: 0 = Stay, 1 = Leave

## Project structure
```text
AI_ML_Integration_in_Java/
├── dataset/
│   └── employee_data.csv
├── model/
├── lib/
├── src/
│   ├── Main.java
│   ├── Employee.java
│   ├── Record.java
│   ├── DataSetLoader.java
│   ├── StandardScaler.java
│   ├── KNNClassifier.java
│   └── Metrics.java
└── README.md
```
