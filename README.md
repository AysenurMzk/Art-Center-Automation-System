# Art Center Automation System

A Java-based console application designed to manage courses and participants for an art center. This project features a simple management interface, participant enrollment tracking, fee calculation logic, and persistent data storage.

## Features

- **Course Management**: 
  - Add new courses with a unique ID.
  - List all available courses.
  - Search for courses by name.
  - Delete courses (with safety checks to ensure no enrolled students are affected).
- **Participant (Trainee) Management**: 
  - Register new participants with their personal details (ID, Name, Age).
  - Enroll participants in multiple courses.
  - Search and delete participants.
  - Detailed listing of participants and their specific courses.
- **Dynamic Fee Calculation**:
  - Automatically calculates total debt based on the number of enrolled courses.
  - Implements a tiered discount system:
    - **1 Course**: Base fee (500 x 4 weeks = 2000 TL).
    - **2 Courses**: 20% discount on the second course.
    - **3 Courses**: 25% discount on the third course.
    - **4+ Courses**: 10% discount on the total amount.
- **Data Persistence**: 
  - Saves and loads data from text files (`kurs.txt` and `kursiyer.txt`).
  - Ensures data is preserved between sessions.

## Project Structure

- `Anasayfa.java`: The main entry point containing the CLI menu and core logic.
- `Kurs.java`: Data model for Course objects.
- `Kursiyer.java`: Data model for Participant objects, implementing the calculation interface.
- `Hesaplama.java`: Interface defining the debt calculation contract.
- `kurs.txt` & `kursiyer.txt`: Plain-text database files.

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed on your system.

### Steps
1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/art-center-automation.git
   ```
2. **Navigate to the source directory**:
   ```bash
   cd art-center-automation/src
   ```
3. **Compile the project**:
   ```bash
   javac package_odev/*.java
   ```
4. **Run the application**:
   ```bash
   java package_odev.Anasayfa
   ```

> [!IMPORTANT]
> **Note on File Paths**: The current version uses hardcoded absolute paths for data files (e.g., `C:\Users\...`). Before running, please ensure you update the file paths in `Anasayfa.java` to match your local environment or use relative paths.

## Screens
The application uses a simple menu-driven console interface:
1. Add Course
2. List Courses
3. Search Course
...
10. Calculate Participant Debt
11. Exit

## License
Distributed under the MIT License. See `LICENSE` for more information.

---
*Developed by Aysenur Mazak*
