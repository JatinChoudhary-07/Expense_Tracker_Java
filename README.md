# ExpenseTracker-Java

A console based Expense Tracker application built using Java.

This project was created while learning core Java concepts through practical implementation instead of isolated syntax exercises.

---

# Preview

```text
==== Expense Tracker ====

1. Add Expenses
2. Delete Expense
3. Show All Expenses
4. Exit

Enter your choice:
```

---

# Features

## Expense Management

* Add single or multiple expenses
* Delete expenses using indexed selection
* Display all stored expenses
* Persistent runtime menu system

## Menu Driven Interface

* Interactive console application
* Continuous execution using loop based navigation
* User friendly prompts and structured flow

## Input Handling

* Dynamic user input using `Scanner`
* Handles multiple data types
* Proper newline buffer management

## Error Handling

* Prevents deletion from empty expense list
* Prevents invalid expense index deletion
* Handles invalid menu choices

---

# Concepts Used

## Core Java

* Classes & Objects
* Constructors
* Methods
* Static Methods
* Object Interaction
* Access Through Objects

## Collections Framework

* `ArrayList`
* Dynamic storage of objects
* List traversal
* List manipulation

## Control Flow

* `while(true)` loop
* `switch-case`
* `for` loops
* Conditional checks

## OOP Principles

* Separation of Concerns
* Modularity
* Encapsulation
* Reusable Methods

---

# Project Structure

```text
ExpenseTracker-Java/
│
├── Main.java
├── Expense.java
├── ExpenseManager.java
├── README.md
└── .gitignore
```

---

# File Responsibilities

## `Main.java`

Handles:

* User interaction
* Menu navigation
* Scanner input
* Runtime flow
* UI related helper methods

---

## `Expense.java`

Represents a single expense object.

### Stores:

* Expense title
* Expense amount
* Expense category

### Methods:

* `displayExpense()`

---

## `ExpenseManager.java`

Handles all expense related operations.

### Features:

* Add expense
* Delete expense
* Display expenses
* Empty list validation

### Uses:

```java
ArrayList<Expense>
```

---

# Current Functionality

## Add Expenses

Users can:

* Add one expense
* Add multiple expenses in a single operation

Example:

```text
Enter number of Expenses: 2
```

---

## Delete Expenses

Displays all expenses and allows deletion using numbered indexing.

Example:

```text
1. Pizza | $250.0 | Food
2. Movie | $500.0 | Entertainment
```

---

## Show All Expenses

Displays all stored expenses in formatted structure.

---

# Sample Execution

```text
==== Expense Tracker ====

1. Add Expenses
2. Delete Expense
3. Show All Expenses
4. Exit

Enter your choice: 1

Enter number of Expenses: 2

Expense 1:
Enter expense title: Pizza
Enter expense amount: 250
Enter expense category: Food
Expense added successfully

Expense 2:
Enter expense title: Movie
Enter expense amount: 500
Enter expense category: Entertainment
Expense added successfully

==== Expense Tracker ====

1. Add Expenses
2. Delete Expense
3. Show All Expenses
4. Exit

Enter your choice: 3

All Expenses:
1. Pizza | $250.0 | Food
2. Movie | $500.0 | Entertainment
```

---

# Design Decisions

## Why Use `ExpenseManager`?

Instead of storing all logic inside `Main.java`, expense operations were separated into a dedicated manager class.

This improves:

* Code readability
* Maintainability
* Modularity
* Scalability

---

## Why Use Methods Like `deleteExpenseInput()`?

The project separates:

### UI Logic

Handled inside:

* `Main.java`

### Business Logic

Handled inside:

* `ExpenseManager.java`

This structure resembles real application architecture.

---

# Future Improvements

Planned features:

* Total expense calculation
* Category filtering
* Expense IDs
* Date & time support
* File handling for persistent storage
* Sorting and searching
* GUI/Web version in future

---

# How To Run

## Compile

```bash
javac *.java
```

## Run

```bash
java Main
```

---

# Learning Outcomes

This project helped reinforce:

* Java syntax
* OOP fundamentals
* Java Collections Framework
* Input handling using Scanner
* Modular project structure
* Console application architecture
* CRUD style operations

---

# Author

Built as a beginner Java project while transitioning from C++ based DSA/problem solving into Java application development.
