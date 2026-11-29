import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Handles saving and loading expenses and monthly budget information.
 * Uses CSV files to preserve user data between application sessions.
 */
public class ExpenseFileManager {

    //Keep file names centralized so all file operations use the same locations
    private static String file_name = "expenses.csv";
    private static String budget_file = "budget.csv";

    /**
     * Saves all expenses to the expenses CSV file.
     * Replaces the previous contents with the current expense list.
     *
     * @param expenses the list of expenses to save
     */
    public static void saveExpenses(ArrayList<Expense> expenses) {
        try {
            FileWriter writer = new FileWriter(file_name);

            //Keep column names in the first row so the CSV is easier to inspect manually.
            writer.write("Amount,Name,Category,Date\n");

            for (Expense expense : expenses) {
                writer.write(expense.toCSV() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving expenses.");
        }
    }

    /**
     * Loads previously saved expenses from the CSV file.
     *
     * @return an ArrayList containing all loaded expenses
     */
    public static ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file_name));

            //The first row contains column names, not actual data
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                //CSV values are stored as text, so numeric and date fields must be
                //parsed before creating Expense objects
                double amount = Double.parseDouble(data[0]);
                String name = data[1];
                String category = data[2];
                LocalDate date = LocalDate.parse(data[3]);

                Expense expense = new Expense(amount, name, category, date);
                expenses.add(expense);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No saved expenses found or unable to read expenses file.");
        }

        return expenses;
    }

    /**
     * Saves the monthly budget to the budget CSV file.
     *
     * @param budget the monthly budget amount to save
     */
    public static void saveBudget(double budget) {
        try {
            FileWriter writer = new FileWriter(budget_file);

            writer.write("MonthlyBudget\n");
            writer.write(budget + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving budget.");
        }
    }

    /**
     * Loads the previously saved monthly budget.
     *
     * @return the saved budget, or 0 if no budget file exists
     */
    public static double loadBudget() {
        double budget = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(budget_file));

            //The first row identifies the value stored in the budget file
            reader.readLine();

            String line = reader.readLine();

            if (line != null) {
                budget = Double.parseDouble(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No saved budget found or unable to read budget file.");
        }

        return budget;
    }
}
