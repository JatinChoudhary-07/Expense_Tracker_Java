public class Expense{

    String title;
    double amount;
    String category;

    public Expense(String title, double amount, String category){
        this.title = title;
        this.amount = amount;
        this.category = category;
    }

    public void displayExpense(){
        System.out.println(title + " | $" + amount + " | " + category);
    }

}  