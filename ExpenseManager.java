import java.util.ArrayList;

public class ExpenseManager {

    ArrayList<Expense> expenses = new ArrayList<>();

    public boolean isEmpty() {
        return expenses.isEmpty();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public void showAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No Expenses found");
            return;
        }
        for (int i = 0; i < expenses.size(); i++){
            System.out.println((i+1) + ". ");
            expenses.get(i).displayExpense();
        }
    }

    public void deleteExpense(int index) {
        if (index < 0 || index >= expenses.size()) {
            System.out.println("Invalide Expense Number");
            return;
        } else {
            expenses.remove(index);
            System.out.println("Expense deleted successfully");
        }
    }

}
