# Student Grade Calculator

[cite_start]A precise, deterministic Java application developed as part of the DecodeLabs Industrial Training Kit (Batch: 2026)[cite: 1, 2, 3]. [cite_start]This project serves as a foundational computational milestone focused on data processing, programmatic logic, and conditional branching[cite: 5, 6, 8].

---

## 📌 Project Overview

[cite_start]The **Student Grade Calculator** is designed to eliminate human calculation error and decision-making subjectivity by processing raw student marks through a rigid logic rules engine[cite: 9, 113]. [cite_start]It acts as a deterministic system where a specific set of initial conditions always yields an exact, reproducible output[cite: 94].

### Key Features
* [cite_start]**Multi-Subject Processing:** Accepts raw numerical marks (0-100) across an arbitrary number of subjects[cite: 24, 180].
* **Input Validation:** Built-in safeguards to reject out-of-bounds metrics, preventing data corruption.
* [cite_start]**Rigid Rules Engine:** Automatically computes total marks, average percentage, and assigns an objective letter grade[cite: 20, 21, 22, 128].

---

## ⚙️ Architectural Framework: IPO Model

[cite_start]The application strictly adheres to the professional **Input-Process-Output (IPO)** architecture[cite: 132]:

1. [cite_start]**Input (Acquisition):** Bridges the external terminal environment with the Java Virtual Machine (JVM) using `java.util.Scanner` to collect raw data[cite: 179, 184].
2. [cite_start]**Process (Transformation):** Executes precise arithmetic operations to accumulate totals and derive percentage averages using safe primitive data types (`int` and `double`)[cite: 7, 181, 182].
3. [cite_start]**Output (Presentation):** Refines and displays a cleanly formatted, predictable performance report[cite: 28, 102, 156].

---

## 🚀 Key Concepts Covered

* [cite_start]Core variables and specific data-type selection (`int`, `double`, `char`)[cite: 30, 181, 182].
* [cite_start]Control flow loop mechanisms for continuous evaluation[cite: 30].
* [cite_start]Conditional structures (`if-else` branching) to simulate a production-grade rules engine[cite: 8, 31, 128].

---

## 🛠️ Grading Criteria

[cite_start]Grades are assigned deterministically based on the following average percentage brackets[cite: 27, 125]:

| Average Percentage Range | Assigned Grade |
|--------------------------|----------------|
| $\ge$ 90%                | A              |
| $\ge$ 80% and < 90%      | B              |
| $\ge$ 70% and < 80%      | C              |
| $\ge$ 60% and < 70%      | D              |
| < 60%                    | F              |

---

## 💻 How To Run the Application

### Prerequisites
* Java Development Kit (JDK) 8 or higher installed.

### Compilation & Execution
1. Save the source code file as `StudentGradeCalculator.java`.
2. Open your terminal or command prompt and navigate to the directory where the file is saved.
3. Compile the Java file:
   ```bash
   javac StudentGradeCalculato.java
