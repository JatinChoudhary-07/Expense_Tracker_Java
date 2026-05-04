import java.util.Scanner;

public class Main {

    public static void addExpenseInput(Scanner sc, ExpenseManager manager) {

        System.out.print("Enter expense title: ");
        String title = sc.nextLine();

        System.out.print("Enter expense amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter expense category: ");
        String category = sc.nextLine();

        Expense expense = new Expense(title, amount, category);

        manager.addExpense(expense);

        System.out.println("Expense added successfully");
    }

    public static void addMultipleExpenses(Scanner sc, ExpenseManager manager) {

        System.out.print("Enter number of Expenses: ");
        int numberOfExpenses = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numberOfExpenses; i++) {
            System.out.println("\nExpense " + (i + 1) + ":");
            addExpenseInput(sc, manager);
        }
    }

    public static void deleteExpenseInput(Scanner sc, ExpenseManager manager) {

        if (manager.isEmpty()) {
            System.out.println("No expenses found");
            return;
        }
        System.out.println("\nAll Expenses:");
        manager.showAllExpenses();

        System.out.print("\nSelect Expense Number to Delete: ");
        int index = sc.nextInt();
        sc.nextLine();

        manager.deleteExpense(index - 1);

        System.out.println("\nUpdated Expenses:");
        manager.showAllExpenses();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseManager manager = new ExpenseManager();

        String menu = """

                ==== Expense Tracker ====

                1. Add Expenses
                2. Delete Expense
                3. Show All Expenses
                4. Exit

                Enter your choice:  """;

        while (true) {

            System.out.print(menu);

            int choice = sc.nextInt();
            sc.nextLine();

            System.out.println();
            switch (choice) {

                case 1:
                    addMultipleExpenses(sc, manager);
                    break;

                case 2:
                    deleteExpenseInput(sc, manager);
                    break;

                case 3:
                    System.out.println("\nAll Expenses: ");
                    manager.showAllExpenses();
                    break;

                case 4:
                    System.out.println("Exiting");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }
}