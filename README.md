# SplitSmart - Expense Splitter CLI

A command-line application for managing and splitting expenses among multiple users. Track who paid what and automatically calculate who owes whom with smart balance management.

## 📋 Features

- **User Management**: Add and manage multiple users
- **Expense Tracking**: Record expenses with multiple participants
- **Smart Balance Calculation**: Automatically calculate who owes whom, including reverse debt netting
- **Balance Management**: View current balances and debts between users
- **Total Expenses**: Track total expenses paid by each user
- **Data Persistence**: Automatically save and load data using serialization
- **Data Reset**: Clear all data when needed

## 🏗️ Project Structure

```
splitsmart_data.ser          # Serialized data file (auto-generated)
src/
└── splitsmart/
    ├── Main.java            # Entry point with interactive CLI menu
    ├── User.java            # User data model
    ├── Expense.java         # Expense data model
    ├── ExpenseService.java  # Business logic for managing users and expenses
    ├── BalanceService.java  # Business logic for managing and calculating balances
    └── FileHandler.java     # Data persistence (save/load)
```

## 🛠️ Technology Stack

- **Language**: Java
- **Build Tool**: Java Compiler (javac)
- **Serialization**: Java Serialization API
- **UI**: Command-Line Interface (CLI)

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command prompt or terminal

### Compilation

From the project root directory, compile the Java files:

```bash
javac -d bin src/splitsmart/*.java
```

This creates compiled `.class` files in the `bin/` directory.

### Running the Application

Run the application with:

```bash
java -cp bin splitsmart.Main
```

## 📖 Usage Guide

### Interactive Menu

When you start the application, you'll see the main menu:

```
=== SplitSmart - Expense Splitter CLI ===
1. Add User
2. Add Expense
3. Show Balances
4. Show Total Expenses per User
5. Reset Data
6. Exit
```

### Example Workflow

#### 1. Add Users

```
Enter choice: 1
Enter user name: Alice
User 'Alice' added successfully.

Enter choice: 1
Enter user name: Bob
User 'Bob' added successfully.

Enter choice: 1
Enter user name: Charlie
User 'Charlie' added successfully.
```

#### 2. Add Expenses

```
Enter choice: 2
Enter payer name: Alice
Enter total amount: 300
Enter participants separated by comma (e.g., A,B,C): Alice,Bob,Charlie
```

This creates an expense where Alice paid ₹300 and it's split equally among 3 people (₹100 each).

#### 3. View Balances

```
Enter choice: 3

--- Current Balances ---
Bob owes Alice ₹100.00
Charlie owes Alice ₹100.00
```

#### 4. View Total Expenses

```
Enter choice: 4

--- Total Expenses per User ---
Alice: ₹300.00
Bob: ₹0.00
Charlie: ₹0.00
```

## 💡 How It Works

### Balance Calculation

The application uses a sophisticated balance management system:

1. **Equal Split**: When an expense is added, the amount is divided equally among all participants
2. **Debt Tracking**: The system tracks who owes whom using a directional balance map
3. **Reverse Debt Netting**: If Person A owes Person B ₹50, and then Person B owes Person A ₹30, the system automatically reduces A's debt to B to ₹20 instead of tracking both debts

### Data Persistence

- **On Exit**: All data is automatically saved to `splitsmart_data.ser` when you exit (option 6)
- **On Startup**: Previously saved data is automatically loaded when the application starts
- **Format**: Data is serialized using Java's native serialization mechanism

## 📝 File Descriptions

### Main.java
- **Purpose**: Entry point of the application
- **Responsibility**: 
  - Manages the interactive CLI menu loop
  - Handles user input and choices
  - Delegates operations to ExpenseService and BalanceService
  - Manages data loading and saving

### User.java
- **Purpose**: Represents a user in the system
- **Features**:
  - Stores user name
  - Tracks total expenses paid by the user
  - Serializable for data persistence

### Expense.java
- **Purpose**: Represents an expense transaction
- **Features**:
  - Stores payer information
  - Stores total amount
  - Stores list of participants who shared the expense
  - Serializable for data persistence

### ExpenseService.java
- **Purpose**: Manages all expense and user operations
- **Key Methods**:
  - `addUser()`: Add a new user to the system
  - `addExpense()`: Record a new expense with participants
  - `showTotalExpenses()`: Display total paid by each user
  - `resetData()`: Clear all users and expenses

### BalanceService.java
- **Purpose**: Manages balance calculations between users
- **Key Features**:
  - Tracks who owes whom using directional debt mapping
  - Implements reverse debt netting algorithm
  - Prevents floating-point precision issues using rounding
  - `updateBalance()`: Update balance between two users
  - `showBalances()`: Display all outstanding debts

### FileHandler.java
- **Purpose**: Handles data persistence
- **Key Methods**:
  - `saveData()`: Serialize and save all data to file
  - `loadData()`: Deserialize and load previously saved data

## 🔄 Data Flow

```
User Input (Main.java)
    ↓
ExpenseService (Business Logic)
    ↓
BalanceService (Balance Calculation)
    ↓
FileHandler (Persistence)
    ↓
splitsmart_data.ser (Storage)
```

## ⚠️ Important Notes

- **User Names**: Must be added before they can be used as payers or participants
- **Equal Split**: Expenses are always split equally among all participants
- **Floating Point**: Amounts are rounded to 2 decimal places to avoid precision issues
- **Data Loss**: Using "Reset Data" (option 5) will clear all data, but you can reload from saved data if you restart without saving

## 🎯 Use Cases

- **Roommate Expenses**: Split rent, utilities, and shared groceries
- **Trip Expenses**: Track group trip costs and debts
- **Project Costs**: Manage shared project expenses among team members
- **Bill Splitting**: Easily split bills among friends or colleagues

## 📄 License

This project is provided as-is for educational purposes.

## 👤 Author

Created as a practical Java application for managing shared expenses.

---

**Happy Expense Splitting! 💰**
