import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String title;
    double amount;

    Expense(String title, double amount) {
        this.title = title;
        this.amount = amount;
    }
}

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    list.add(new Expense(title, amount));
                    break;

                case 2:
                    for (Expense e : list)
                        System.out.println(e.title + " - " + e.amount);
                    break;

                case 3:
                    double total = 0;
                    for (Expense e : list)
                        total += e.amount;
                    System.out.println("Total: " + total);
                    break;
            }

        } while (choice != 4);

        sc.close();
    }
}