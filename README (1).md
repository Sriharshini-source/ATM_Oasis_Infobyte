# 🏧 ATM Simulation System

> A Java-based console ATM simulation supporting login, deposits, withdrawals, transfers, and transaction history.

![Language](https://img.shields.io/badge/Language-Java-orange) ![Platform](https://img.shields.io/badge/Platform-Console-blue) ![License](https://img.shields.io/badge/License-MIT-green)

---

## 📖 Overview

The ATM Simulation System is a console-based Java application that mimics real-world ATM functionality. It supports secure user login with a User ID and PIN, and provides a full set of banking operations including deposits, withdrawals, fund transfers, and transaction history — all tracked with timestamps.

---

## ✨ Features

- 🔐 Secure login with **User ID + PIN** authentication
- 💰 **Deposit** funds into your account
- 🏧 **Withdraw** funds with insufficient balance protection
- 🔁 **Transfer** funds to another user by recipient ID
- 📜 Full **transaction history** with timestamps
- ✅ Input validation to handle invalid or non-numeric entries
- 🚪 Clean session termination via the Quit option

---

## 🏗️ Project Structure

```
ATM.java
│
├── Transaction       — Stores type, amount, and timestamp of each operation
├── Account           — Manages balance, deposits, withdrawals, and history
├── User              — Holds user credentials and links to their Account
└── ATM               — Core ATM logic, menu system, and operation handlers
```

---

## 🔐 Demo Credentials

| Field   | Value   |
|---------|---------|
| User ID | `oasis` |
| PIN     | `123`   |
| Balance | $5000.00 |

> ⚠️ These credentials are hardcoded for demonstration purposes.

---

## 🎮 ATM Menu Options

| Option | Action              |
|--------|---------------------|
| 1      | Transaction History |
| 2      | Withdraw            |
| 3      | Deposit             |
| 4      | Transfer            |
| 5      | Quit                |

---

## 🛠️ Requirements

- Java Development Kit (JDK) 8 or higher
- Any terminal or command prompt
- No external libraries or dependencies required

---

## 🚀 How to Run

**Step 1 — Compile**
```bash
javac ATM.java
```

**Step 2 — Run**
```bash
java ATM
```

---

## 💻 Sample Session

```
--- WELCOME TO ATM LOGIN ---
User ID: oasis
User PIN: 123
Login Successful!

--- ATM MAIN MENU ---
1. Transaction History
2. Withdraw
3. Deposit
4. Transfer
5. Quit
Enter choice: 3
Enter amount: $1000
Deposit complete.

Enter choice: 2
Enter amount: $500
Success! Remaining Balance: $5500.0

Enter choice: 4
Recipient ID: john
Amount: $200
Transfer successful.

Enter choice: 1

========== TRANSACTION HISTORY ==========
[Wed Apr 01 ...] Deposit         : $1000.00
[Wed Apr 01 ...] Withdrawal      : $500.00
[Wed Apr 01 ...] Transfer to john: $200.00
==========================================

Enter choice: 5
Session terminated. Goodbye!
```

---

## 🧱 Class Breakdown

### `Transaction`
Represents a single banking operation. Stores the type (Deposit, Withdrawal, Transfer), amount, and an auto-generated timestamp using `new Date()`.

### `Account`
Manages the user's balance and transaction history. Provides `deposit()`, `withdraw()` (with balance check), and `addTransferRecord()` methods, plus `displayHistory()` to print all past transactions.

### `User`
Holds the user's credentials (`userId`, `userPin`) and owns an `Account` instance. Acts as the link between login identity and banking data.

### `ATM`
The core engine. Drives the interactive menu loop, reads user input, and delegates operations to the appropriate `Account` methods via the `User` object.

---

## ⚠️ Known Limitations

- Only **one hardcoded demo user** — no multi-user support or persistent storage
- Transfers record only on the **sender's** side; the recipient account is not updated
- No **PIN masking** — the PIN is visible as plain text during input
- Balance is **reset on every run** — no file or database persistence

---

## 🔮 Possible Improvements

- Add multi-user support with a `HashMap` of users
- Persist data using file I/O or a database
- Mask PIN input using `Console.readPassword()`
- Add deposit/withdrawal limits and daily caps
- Implement proper two-sided transfer between accounts

---

## 📄 License

This project is licensed under the [MIT License](LICENSE) — free to use, modify, and distribute.
