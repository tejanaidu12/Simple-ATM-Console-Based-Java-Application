**Simple ATM – Java Console Application**

Simple ATM is a beginner-friendly Java console application that simulates real ATM functionalities. It allows users to log in securely using a PIN and perform essential banking operations such as checking balance, depositing money, withdrawing funds, changing their PIN, and viewing transaction history.

This project demonstrates Java fundamentals, OOP concepts, interfaces, custom exceptions, and menu-driven program design.

📁 Project Structure
/src
 ├── ATMApp.java          # Main application controller
 ├── ATMFunctions.java    # Interface for ATM operations
 ├── BaseATM.java         # Base class implementing ATM logic
 ├── Main.java            # Entry point (contains main method)
 ├── SimpleATM.java       # Handles menu, PIN check, and flow
 └── User.java            # User account details and PIN storage

 **✨ Features**
**🔐 Secure Login**

PIN authentication with 3 attempts

Handles invalid and incorrect inputs using custom exceptions

**🧾 Core ATM Operations**

Check Balance

Deposit Money

Withdraw Money (with balance validation)

Change PIN

View Transaction History

Exit

**🛠️ Technical Highlights**

Object-Oriented Design

Interface implementation (ATMFunctions)

Custom exception handling

Clean console-based menu flow

Array/List-based storage for transaction history

**How to Run**

Clone the repository:
git clone https://github.com/tejanaidu12/Simple-ATM-Console-Based-Java-Application
.git
Open the project in your Java IDE (Eclipse/IntelliJ/VS Code).
Run the Main.java file.
