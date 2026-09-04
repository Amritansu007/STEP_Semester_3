# STEP Semester 3

## Date: 05-09-2026

**Today's Work:**

- Completed Week 4 OOP and Programming Constructs problems.
- Created the `feature/session_4` branch from `develop`.
- Configured the Java source path in VS Code using `.vscode/settings.json`.
- Organized the Week 4 problems under the `oop` package with `class_problems` and `assignment_problems` sub-packages.
- Completed 5 practice problems:
  - Library Book Cataloguing
  - Payroll Batch Bonus Round
  - Late Fees — Skip the On-Time Accounts
  - One-Time College Setup, Many Students
  - Account Batch Payments
- Completed 5 assignment problems:
  - Overloaded Constructors for Hackathon Registration
  - `this` Keyword for Canteen Inventory — Batch Restock
  - `final` Method — Parking Overstay Fine Calculator
  - Static Block — Library Membership Card Setup
  - `instanceof` Inside a Loop — Canteen Closing-Time Payment Dispatch
- Practiced constructor chaining using `this()`.
- Practiced the `this` keyword for resolving field and parameter naming clashes.
- Practiced `final` methods, static blocks, and `instanceof`.
- Tested and ran the completed Java programs in VS Code.
- Pushed the completed Week 4 work to `feature/session_4`.

**Next Session Plan:**

- Continue with the next STEP Semester 3 session.
- Create the corresponding feature branch from `develop`.
- Organize the new session's code according to the required topic and package structure.
- Complete and test the practice and assignment problems for the session.

**Issues Faced:**

- Some Week 4 files were initially placed in the wrong sub-package.
- Corrected the folder structure so that practice problems are under `class_problems` and assignment problems are under `assignment_problems`.
- `Payment.java` initially contained duplicate `Payment` class definitions, which caused a duplicate-class error.
- Separated `Payment` and `CardPayment` into their respective Java files.
- Verified that similarly named classes such as `Item` and `ParkingTicket` can exist in both packages because they belong to different Java packages.

---

## Date: 29-08-2026

**Today's Work:**

- Set up the GitHub repository for STEP Semester 3 following the required branching structure.
- Created the `develop` branch as the base project branch.
- Created the `feature/session_1` branch for Session 1 coding work.
- Set up the `string` topic package with `class_problems` and `assignment_problems` sub-packages.
- Completed 5 practice problems:
  - Rock-Paper-Scissors Game
  - Palindrome Checker using three approaches
  - BMI Calculator for a Team
  - First Non-Repeating Character
  - Reverse Customer Name
- Completed 5 assignment problems:
  - The Exam Hall Seat Duplication Checker
  - The Typing Speed Test Accuracy Checker
  - The Traffic Signal Streak Analyzer
  - The Warehouse Inventory Balancer
  - The Movie Review Word Length Profiler
- Configured the Java development environment in VS Code.
- Tested and ran the completed Java programs.

**Next Session Plan:**

- Continue with the next STEP Semester 3 session.
- Create the corresponding feature branch from `develop`.
- Organize the new session's code according to the required topic and package structure.
- Complete and test the practice and assignment problems for the session.

**Issues Faced:**

- VS Code initially displayed an `Incorrect Package` warning for Java files.
- The Java source path was configured to `src/main/java` in the VS Code workspace settings.
- The Java language server required a window reload before newly created Java files were recognized correctly.
- The generic Code Runner initially caused package-related execution errors, so the Java extension's Run command was used instead.