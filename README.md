🏦 ATM / Bank Management System

A fully functional desktop banking application built using Java Swing, AWT, and MySQL.
It supports secure login, multi-step signup, complete banking operations, and real-time transaction validation using MySQL triggers and stored procedures.
Designed as a simulation of a real ATM interface.

✨ Key Features

🔐 Authentication & Security
🔑 PIN-based login
📝 Three-step signup process (personal, additional & account details)
✔️ Input validation for every field
🔒 Secure database connection using JDBC
💳 Banking Operations
💰 Deposit money
🏧 Withdraw money
⚡ Fast Cash options
📊 Balance Enquiry
🧾 Mini Statement (shows recent transactions)
🔄 Change PIN
📜 Full transaction history logging

🗄️ Database & Logic

🛢️ MySQL backend
🔁 Automatic balance update

🚫 Triggers to:

Prevent negative balance
Block unusually large withdrawals
Log suspicious withdrawal attempts

⚙️ Stored procedures for:

Deposits
Withdrawals
Transaction validation

🎨 User Interface

💻 Built with Java Swing & AWT
🖼️ Custom icons and ATM-style layout
🎯 Simple, clean, user-friendly design

🚀 How to Run Locally

1️⃣ Clone the repository
git clone https://github.com/<your-username>/Bank-Management-System.git

2️⃣ Open in NetBeans
File → Open Project → Select the folder.

3️⃣ Set up MySQL
Create a database

Import BankQuery.sql

4️⃣ Update database credentials in Conn.java
String url = "jdbc:mysql://localhost:3306/bankmanagement";
String user = "root";
String pass = "yourpassword";

5️⃣ Run the project
Press Shift + F6 or click Run Project.
