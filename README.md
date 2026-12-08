# Personal Expense Tracker (Java)

A simple console-based Personal Expense Tracker developed using Java. This application helps users manage their income and expenses, calculate their current balance, and store transaction records using file handling.

## Features

- Add income transactions
- Add expense transactions
- View all transactions
- Check total income, total expenses, and current balance
- Delete transactions
- Search transactions by description or type
- Validate user inputs
- Save transactions permanently using file handling
- Load previous transactions when the application starts
- Format currency values to two decimal places

## Technologies Used

- Java
- Java Collections (`ArrayList`)
- File Handling (`FileWriter`, `FileReader`, `BufferedReader`)
- Exception Handling
- VS Code

## Project Structure

```text
personal-expense-tracker/
├── src/
│   └── Main.java
├── transactions.txt
└── README.md
```

## How to Run

1. Clone or download this repository.
2. Open the project folder in VS Code.
3. Make sure Java JDK is installed.
4. Open the terminal in the project folder.
5. Compile the program:

```bash
javac -d out src/Main.java
```

6. Run the application:

```bash
java -cp out Main
```

## Application Menu

```text
1. Add Income
2. Add Expense
3. View Transactions
4. Check Balance
5. Delete Transaction
6. Search Transactions
7. Exit
```

## Data Storage

Transaction records are stored in `transactions.txt`. Existing transactions are loaded automatically when the application starts.

## Future Improvements

- Add a graphical user interface (GUI)
- Introduce database integration using MySQL
- Generate monthly expense reports
- Add transaction categories

## Author

**Muhammadh Ahnaff**

ICT Undergraduate  
University of Vavuniya, Sri Lanka

GitHub: [AMA-Cypher](https://github.com/AMA-Cypher)

---

*This project was developed as a Java programming learning project.*