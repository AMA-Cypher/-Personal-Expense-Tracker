
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class Main {
    static double totalIncome = 0;
    static double totalExpense = 0;

    static ArrayList<String> transactions = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        loadTransactions();

        int choice;

        while (true) {

            System.out.println("\n==============================");
            System.out.println("   PERSONAL EXPENSE TRACKER");
            System.out.println("==============================");

            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. Check Balance");
            System.out.println("5. Delete Transaction");
            System.out.println("6. Search Transactions");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number from 1 to 7.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter income amount: ");

                    String incomeInput = scanner.nextLine();

                    double income;

                    try {
                        income = Double.parseDouble(incomeInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount! Please enter a valid number.");
                        break;
                    }

                    if (!Double.isFinite(income) || income <= 0) {
                        System.out.println("Invalid amount! Please enter a valid positive amount.");
                        break;
                    }

                    System.out.print("Enter income description: ");
                    String description = scanner.nextLine();

                    if (description.trim().isEmpty()) {
                        System.out.println("Invalid description! Description cannot be empty.");
                        break;
                    }
                    
                    totalIncome += income;
                    transactions.add("Income: Rs. " + income + " | " + description);
                    saveTransactions();

                    System.out.println("\nIncome Added Successfully!");
                    System.out.println("Amount: Rs. " + formatCurrency(income));
                    System.out.println("Description: " + description);
                    break;

                case 2:
                    System.out.print("Enter expense amount: ");

                    String expenseInput = scanner.nextLine();

                    double expense;

                    try {
                        expense = Double.parseDouble(expenseInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount! Please enter a valid number.");
                        break;
                    }

                    if (!Double.isFinite(expense) || expense <= 0) {
                        System.out.println("Invalid amount! Please enter a valid positive amount.");
                        break;
                    }
                    
                    System.out.print("Enter expense description: ");
                    String expenseDescription = scanner.nextLine();

                    if (expenseDescription.trim().isEmpty()) {
                        System.out.println("Invalid description! Description cannot be empty.");
                        break;
                    }

                    totalExpense += expense;
                    transactions.add("Expense: Rs. " + expense + " | " + expenseDescription);
                    saveTransactions();

                    System.out.println("\nExpense Added Successfully!");
                    System.out.println("Amount: Rs. " + formatCurrency(expense));
                    System.out.println("Description: " + expenseDescription);
                    break;

                case 3:
                    System.out.println("\n========== ALL TRANSACTIONS ==========");

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions found!");
                    } else {
                        for (int i = 0; i < transactions.size(); i++) {
                            String transaction = transactions.get(i);

                            String typeAndAmount = transaction.split(" \\| ", 2)[0];

                            String transactionDescription = getTransactionDescription(transaction);

                            String amountText = typeAndAmount.substring(typeAndAmount.indexOf("Rs. ") + 4);

                            double amount = Double.parseDouble(amountText);

                            String type = typeAndAmount.startsWith("Income:") ? "Income" : "Expense";

                            System.out.println((i + 1) + ". " + type + ": Rs. "
                                + formatCurrency(amount) + " | " + transactionDescription);
                        }
                    }

                    System.out.println("======================================");
                    break;

                case 4:
                    double balance = totalIncome - totalExpense;

                    System.out.println("\n========== BALANCE DETAILS ==========");
                    System.out.println("Total Income: Rs. " + formatCurrency(totalIncome));
                    System.out.println("Total Expense: Rs. " + formatCurrency(totalExpense));
                    System.out.println("-------------------------------------");
                    System.out.println("Current Balance: Rs. " + formatCurrency(balance));
                    System.out.println("=====================================");
                    break;

                case 5:
                    System.out.println("\n========== DELETE TRANSACTION ==========");

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions available to delete!");
                    } else {
                        for (int i = 0; i < transactions.size(); i++) {
                            String transaction = transactions.get(i);

                            String typeAndAmount = transaction.split(" \\| ", 2)[0];

                            String transactionDescription = getTransactionDescription(transaction);

                            String amountText = typeAndAmount.substring(
                                    typeAndAmount.indexOf("Rs. ") + 4);

                            double amount = Double.parseDouble(amountText);

                            String type = typeAndAmount.startsWith("Income:") ? "Income" : "Expense";

                            System.out.println((i + 1) + ". " + type + ": Rs. "
                                    + formatCurrency(amount) + " | " + transactionDescription);
                        }

                        System.out.print("Enter transaction number to delete: ");
                        String deleteInput = scanner.nextLine();

                        int deleteChoice;

                        try {
                            deleteChoice = Integer.parseInt(deleteInput);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input! Please enter a valid transaction number.");
                            break;
                        }

                        if (deleteChoice >= 1 && deleteChoice <= transactions.size()) {

                            String deletedTransaction = transactions.remove(deleteChoice - 1);

                            if (deletedTransaction.startsWith("Income:")) {
                                String amountText = deletedTransaction.split(" \\| ")[0]
                                .replace("Income: Rs. ", "");
                                totalIncome -= Double.parseDouble(amountText);
                            } else if (deletedTransaction.startsWith("Expense:")) {
                                String amountText = deletedTransaction.split(" \\| ")[0]
                                .replace("Expense: Rs. ", "");
                                totalExpense -= Double.parseDouble(amountText);
                            }

                            saveTransactions();

                            System.out.println("Transaction deleted successfully!");
                        } else {
                            System.out.println("Invalid transaction number!");
                        }
                    }

                    break;

                case 6:
                    System.out.print("Enter description or type to search: ");
                    String searchText = scanner.nextLine();

                    if (searchText.trim().isEmpty()) {
                        System.out.println("Invalid search! Please enter a description or type.");
                        break;
                    }

                    boolean found = false;

                    System.out.println("\n========== SEARCH RESULTS ==========");

                    for (int i = 0; i < transactions.size(); i++) {
                        if (transactions.get(i).toLowerCase().contains(searchText.toLowerCase())) {
                            String transaction = transactions.get(i);

                            String typeAndAmount = transaction.split(" \\| ", 2)[0];

                            String transactionDescription = getTransactionDescription(transaction);

                            String amountText = typeAndAmount.substring(
                                typeAndAmount.indexOf("Rs. ") + 4);

                            double amount = Double.parseDouble(amountText);

                            String type = typeAndAmount.startsWith("Income:") ? "Income" : "Expense";

                            System.out.println((i + 1) + ". " + type + ": Rs. "
                                + formatCurrency(amount) + " | " + transactionDescription);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No matching transactions found!");
                    }

                    System.out.println("====================================");
                    break;

                case 7:
                    System.out.println("\nThank you for using our application!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    public static void saveTransactions() {
        try (FileWriter writer = new FileWriter("transactions.txt")) {

            for (String transaction : transactions) {
                writer.write(transaction + "\n");
            }

            System.out.println("Transactions saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }

    public static void loadTransactions() {
        try (BufferedReader reader = new BufferedReader(
            new FileReader("transactions.txt"))) {

            String transaction;

            while ((transaction = reader.readLine()) != null) {
                transactions.add(transaction);

                String amountText = transaction.split(" \\| ")[0];

                if (transaction.startsWith("Income:")) {
                    double amount = Double.parseDouble(
                        amountText.replace("Income: Rs. ", ""));
                    totalIncome += amount;

                } else if (transaction.startsWith("Expense:")) {
                    double amount = Double.parseDouble(
                        amountText.replace("Expense: Rs. ", ""));
                    totalExpense += amount;
                }
            }

            System.out.println("Transactions loaded successfully!");

        } catch (IOException e) {
            System.out.println("No previous transactions found.");
        }
    }

    public static String getTransactionDescription(String transaction) {
        String[] parts = transaction.split(" \\| ", 2);

        if (parts.length > 1) {
            return parts[1];
        }

        return "";
    }

    public static String formatCurrency(double amount) {
        return String.format("%,.2f", amount);
    }
}
