# Student Registration System

> **A Java Swing-Based Desktop Application for Student Registration and Record Management.**

[![Language](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.oracle.com/java/)
[![GUI Framework](https://img.shields.io/badge/GUI-Java%20Swing%20%26%20AWT-blue.svg)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![Architecture](https://img.shields.io/badge/Architecture-MVC%20Pattern-green.svg)](#-oop-concepts-used)
[![Storage](https://img.shields.io/badge/Storage-In--Memory%20(ArrayList)-yellow.svg)](#-storage-mechanism)
[![Build Tool](https://img.shields.io/badge/Build-Standard%20javac-lightgrey.svg)](#-how-to-run)

---

## 📑 Table of Contents
1. [Project Overview](#-project-overview)
2. [Features](#-features)
3. [Technologies Used](#-technologies-used)
4. [Application Screenshots](#-application-screenshots)
5. [Project Structure](#-project-structure)
6. [Installation and Setup](#-installation-and-setup)
7. [How to Run](#-how-to-run)
8. [Application Workflow](#-application-workflow)
9. [Form Validation](#-form-validation)
10. [Storage Mechanism](#-storage-mechanism)
11. [OOP Concepts Used](#-oop-concepts-used)
12. [Learning Outcomes](#-learning-outcomes)
13. [Future Enhancements](#-future-enhancements)
14. [Author](#-author)

---

## 📖 Project Overview

The **Student Registration System** is a standalone desktop application developed in pure **Core Java**, utilizing **Java Swing** and **Java AWT**. It provides an intuitive, modern, and structured user interface for educational institutions to register students, view registered profiles, filter/search student records, and manage student details efficiently.

Designed as an individual college practical project, it illustrates the practical application of core **Object-Oriented Programming (OOP)** concepts, event-driven programming through the **Delegation Event Model**, multi-panel view management using `CardLayout`, custom tabular representation via `JTable` / `DefaultTableModel`, and high-integrity data validation using regular expressions.

The application operates entirely **in-memory** using Java's `ArrayList` collection, requiring no external database or third-party libraries.

---

## ✨ Features

- **📊 Modern Dashboard with Real-Time Statistics**:
  - Live metric card displaying total registered students.
  - Department breakdown tracker (Computer, IT, Mechanical, Civil, ENTC).
  - Quick action shortcuts to register students, inspect tables, and refresh metrics.
- **📝 Comprehensive Student Registration Form**:
  - Inputs for Roll Number, Full Name, Email Address, 10-digit Mobile Number, Gender (radio group), Department (combobox), Academic Year (combobox), Date of Birth, and Residential Address (scrollable text area).
- **🛡️ Strict Input Validation**:
  - Checks for non-empty required fields.
  - Ensures Roll Numbers are unique across all records.
  - Validates email formats using regular expressions.
  - Validates mobile numbers to ensure exactly 10 digits.
  - Validates Date of Birth format (`YYYY-MM-DD`), checking calendar limits and leap years.
  - Displays user-friendly warning and error popups via `JOptionPane`.
- **🚫 Duplicate Roll Number Prevention**:
  - Verifies roll numbers against active in-memory records prior to saving, preventing collision.
- **📋 Registered Student Records (JTable)**:
  - Clean, responsive table showing Roll Number, Name, Email, Mobile, Gender, Department, Academic Year, and Date of Birth.
  - High-contrast custom header renderer (`#1E293B` dark navy background with bold white text) designed to render consistently across operating systems.
  - Alternating row styling with custom selection highlights.
- **🔍 Search Functionality**:
  - Search by either student name or roll number (case-insensitive substring match).
  - Instant table filtering with notification dialog if no matches are found.
- **👁️ Detailed Student Profile View**:
  - Double-click any row or click **"View Details"** to open a clean formatted profile popup including complete residential address.
- **🗑️ Delete Student Records**:
  - Remove selected student with an explicit `JOptionPane.YES_NO_OPTION` confirmation prompt.
  - Automatically updates dashboard counts and records table upon deletion.
- **🔄 Reset and Refresh Controls**:
  - **Reset Form** button to clear input fields and reset dropdowns.
  - **Reset / Refresh** button to clear search filters and reload all active records.
- **🎨 Attractive Graphical User Interface**:
  - Modern deep navy sidebar (`#0F172A`) with high-contrast navigation tabs (`NavButton`).
  - Smooth card-swapping via `CardLayout` inside a single unified window.

---

## 🛠️ Technologies Used

| Technology / Component | Purpose |
| :--- | :--- |
| **Java (JDK 8+)** | Core programming language |
| **Java Swing (`javax.swing.*`)** | GUI widgets (`JFrame`, `JPanel`, `JButton`, `JTextField`, `JTextArea`, `JComboBox`, `JRadioButton`, `JTable`, `JScrollPane`, `JOptionPane`) |
| **Java AWT (`java.awt.*`)** | Layout managers, font rendering, custom graphics painting (`Graphics2D`), color definitions |
| **Layout Managers** | `BorderLayout`, `CardLayout`, `GridBagLayout`, `GridLayout`, `FlowLayout` |
| **Event Handling** | `ActionListener`, `MouseAdapter`, `MouseListener`, `WindowAdapter` |
| **Java Collections Framework** | `ArrayList<Student>` for dynamic in-memory data storage |
| **Regular Expressions (`java.util.regex`)** | Format verification for email addresses, mobile numbers, and dates |
| **Thread Management** | `SwingUtilities.invokeLater()` on the Event Dispatch Thread (EDT) |

> **Note**: This application strictly uses standard Java libraries. It **does not** use MySQL, JDBC, external databases, or third-party UI dependencies.

---

## 📸 Application Screenshots

> *Add your application screenshots to a `screenshots/` folder in the root directory using the filenames below.*

### Dashboard
![Dashboard](screenshots/dashboard.png)
*Live dashboard displaying registered student count, storage mode, department breakdown, and quick actions.*

### Student Registration Form
![Student Registration Form](screenshots/registration-form.png)
*Structured registration form with input fields, dropdown selections, gender radio buttons, and action controls.*

### Registered Student Records
![Registered Student Records](screenshots/student-records.png)
*Interactive JTable showing registered students, search bar, view details, and record deletion.*

### Student Detailed Profile
![Student Detailed Profile](screenshots/student-details.png)
*Profile dialog displaying full information, including residential address, for a selected student.*

---

## 📁 Project Structure

```text
StudentRegistrationSystem/
├── compile.bat              # Windows batch script to compile Java sources
├── run.bat                  # Windows batch script to launch the application
├── README.md                # Project documentation
└── src/
    ├── Main.java            # Main application window, sidebar navigation, CardLayout
    ├── Student.java         # Encapsulated Student model (POJO)
    ├── StudentManager.java  # In-memory storage & business logic (ArrayList)
    ├── Dashboard.java       # Dashboard view with metrics and quick navigation
    ├── RegistrationForm.java# Registration form view with validation integration
    ├── StudentRecords.java  # JTable view with search, view details, and delete
    └── Validation.java      # Static validation utilities and dialog helpers
```

---

## ⚙️ Installation and Setup

### Prerequisites
1. **Java Development Kit (JDK)**: JDK 8 or higher (JDK 17, 21, or 26 recommended).
   - Verify installation:
     ```bash
     javac -version
     java -version
     ```
2. **Code Editor / IDE** (Optional): VS Code, IntelliJ IDEA, Eclipse, or NetBeans.
3. **Git** (Optional): For cloning the repository.

### Step-by-Step Setup
1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/Student-Registration-System.git
   ```
2. **Navigate to the project folder**:
   ```bash
   cd Student-Registration-System
   ```
3. **Open the project in VS Code / IDE** (optional):
   ```bash
   code .
   ```

---

## 🚀 How to Run

### Method 1: Using Windows Batch Scripts (Quickest)
- **Compile**: Double-click `compile.bat` or run:
  ```cmd
  compile.bat
  ```
- **Run**: Double-click `run.bat` or run:
  ```cmd
  run.bat
  ```

---

### Method 2: Using Command Prompt or PowerShell

1. Navigate to the `src` directory:
   ```powershell
   cd src
   ```
2. Compile all `.java` source files:
   ```powershell
   javac -encoding UTF-8 *.java
   ```
3. Execute the `Main` class:
   ```powershell
   java Main
   ```

*(If Java is installed at a custom path on Windows, invoke `java.exe` directly, for example: `& "C:\Program Files\Java\jdk-26.0.2\bin\java.exe" Main`)*.

---

### Method 3: In an IDE (VS Code / IntelliJ IDEA / Eclipse)
1. Import or open the project folder.
2. Ensure `src` is marked as the **Sources Root**.
3. Open `src/Main.java`.
4. Run the `main(String[] args)` method.

---

## 🔄 Application Workflow

```text
[ Application Launch ]
         │
         ▼
[ Dashboard View ] ──► View Live Statistics & Department Distribution
         │
         ├──► Click "Register Student"
         │          │
         │          ▼
         │   [ Registration Form ] ──► Enter Details (Roll No, Name, Email, Mobile, etc.)
         │          │
         │          ▼
         │   [ Validation Check ] ──► Check Empty Fields, Duplicate Roll, Regex Patterns
         │          │
         │          ├── (Invalid) ──► Show JOptionPane Error Message
         │          │
         │          └── (Valid)   ──► Add to ArrayList<Student> & Show Success Dialog
         │                                  │
         │                                  ▼
         └──► Click "Student Records" ◄─────┘
                    │
                    ▼
             [ Records Table ]
                    │
                    ├──► [ Search Records ] ──► Filter by Name or Roll Number
                    ├──► [ View Details ]   ──► Inspect Complete Profile Dialog
                    ├──► [ Delete Student ] ──► Confirmation Dialog ──► Remove from Memory
                    └──► [ Reset / Refresh] ──► Reload All In-Memory Records
```

---

## 🔍 Form Validation

The `Validation.java` utility class validates all input fields before an object is created and added to the system:

| Field | Validation Rule | Implementation Details |
| :--- | :--- | :--- |
| **Roll Number** | Required, Unique | Checked for non-empty string; queried against `StudentManager.isRollNumberExists()` |
| **Full Name** | Required, Minimum length | Must not be empty; minimum 3 characters |
| **Email Address** | Required, Valid format | Checked via regex pattern `^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,6}$` |
| **Mobile Number** | Required, 10 digits | Checked via regex pattern `^[0-9]{10}$` (numeric only) |
| **Gender** | Required | One of Male, Female, or Other must be selected via `ButtonGroup` |
| **Department** | Required | Must select a valid department (not default placeholder) |
| **Academic Year** | Required | Must select a valid academic year (not default placeholder) |
| **Date of Birth** | Required, Format & Limits | Checked via regex `^\d{4}-\d{2}-\d{2}$`; validates month (1–12), day limits (1–31), and leap years |
| **Address** | Required | Residential address text area must not be empty |

If validation fails, a `JOptionPane.WARNING_MESSAGE` popup describes the required correction.

---

## 💾 Storage Mechanism

This project uses an **in-memory data architecture**:
- Records are stored inside an `ArrayList<Student>` encapsulated within `StudentManager.java`.
- Sample student records are pre-seeded upon launch to allow immediate testing of search, view, and delete operations.
- **Important Notes**:
  - **No external database** (such as MySQL, SQLite, or Oracle) is used.
  - **No file storage** (such as CSV or JSON serialization) is used.
  - Data remains accessible throughout the runtime session.
  - **Data is temporary**: all new registrations, modifications, and deletions reset once the application is closed.

---

## 🧠 OOP Concepts Used

This application demonstrates fundamental Object-Oriented Programming (OOP) principles:

1. **Classes and Objects**:
   - `Student` serves as a blueprint representing individual student entities.
   - `StudentManager` instantiates and manages collections of student objects.
   - View classes (`Dashboard`, `RegistrationForm`, `StudentRecords`) encapsulate distinct visual panels.

2. **Encapsulation**:
   - `Student.java` declares all attributes as `private` (`rollNumber`, `fullName`, `email`, etc.).
   - Access and modifications occur through public getters and setters, protecting state integrity.

3. **Constructors**:
   - Default constructor and parameterized constructors in `Student.java` enable structured object initialization and whitespace sanitization.

4. **Methods & Modularity (Separation of Concerns)**:
   - Specific tasks are divided into dedicated methods: `addStudent()`, `deleteStudent()`, `searchStudents()`, `isRollNumberExists()`, `validateStudentForm()`.

5. **Inheritance**:
   - `Main` extends `javax.swing.JFrame` to create the top-level application window.
   - `Dashboard`, `RegistrationForm`, and `StudentRecords` extend `javax.swing.JPanel` to create reusable view components.
   - `NavButton` extends `javax.swing.JButton` with custom 2D painting.

6. **Event Handling (Delegation Event Model)**:
   - Uses `ActionListener` with lambda expressions for button interactions.
   - Uses `MouseAdapter` for interactive button hover transitions and table double-click detection.
   - Uses `WindowAdapter` on `Main` to intercept window close requests and prompt for exit confirmation.

---

## 🎯 Learning Outcomes

Through the design and implementation of this system, key software engineering and Java competencies were gained:
- Designing modular desktop GUIs using **Java Swing** and **Java AWT**.
- Applying effective **Layout Managers** (`BorderLayout`, `CardLayout`, `GridBagLayout`, `GridLayout`, `FlowLayout`) to build clean, responsive desktop windows.
- Implementing the **Model-View-Controller (MVC)** architectural design pattern in a desktop environment.
- Using Java's **Event Dispatch Thread (EDT)** with `SwingUtilities.invokeLater()` for thread-safe UI rendering.
- Implementing in-memory data structures using the **Java Collections Framework** (`ArrayList`).
- Writing regular expressions for form input sanitization and validation.
- Customizing `JTable` rendering using `DefaultTableModel` and `DefaultTableCellRenderer` to avoid platform-specific Look and Feel glitches.

---

## 🔮 Future Enhancements

The following features can be considered for future versions:
- **Persistent Database Integration**: Connect to MySQL or SQLite using JDBC to persist student data across restarts.
- **Student Record Editing**: Allow updating existing student records directly from the table.
- **Export Capabilities**: Export student records to PDF documents or Excel (`.xlsx` / `.csv`) spreadsheets.
- **User Authentication**: Implement a secure Login and Role-Based Access Control (Admin / Faculty / Student) dialog.
- **Profile Photo Upload**: Enable attaching and displaying student passport-sized photographs.

---

## 👤 Author

- **Project**: Student Registration System
- **Academic Context**: Developed as an individual college Object-Oriented Programming (OOP) practical project.
- **Developer**: *[Basvaraj Tammewar]*
- **GitHub**: *[Basvaraj1999](https://github.com/Basvaraj1999)*
- **Institution**: *[Zeal Collage of Engineering,Pune]*

---

*Developed using pure Core Java, AWT, and Swing.*
