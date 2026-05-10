package a19_03_expenseTracker;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Float> expenses = Arrays.asList(
                12.5f, 13.55f, 23.5f, 123.45f, 122.52f, 113.46f, 143.3f, 123.4f,
                126.55f, 7.8f, 122.6f, 185.3f, 210.59f, 1.99f, 155.0f, 55.4f,
                254.35f, 122.55f, 120.99f, 121.0f
        );

        List<Float> expensesMutable = new ArrayList<>(expenses);

        System.out.println("1. Total expenses");
        System.out.println("2. Total expenses above amount");
        System.out.println("3. Total expenses with tolerance");
        System.out.println("Choose option:");

        int option = sc.nextInt();

        switch (option) {
            case 1:
                double total = totalExpenses(expensesMutable);
                System.out.printf("Total expenses: %.2f\n", total);
                break;

            case 2:
                System.out.print("Enter amount: ");
                float amount = sc.nextFloat();
                float totalAbove = totalAbove(expensesMutable, amount);
                System.out.printf("Expenses: %.2f\n", totalAbove);
                break;

            case 3:
                System.out.print("Enter value: ");
                float value = sc.nextFloat();
                System.out.print("Enter tolerance: ");
                float tolerance = sc.nextFloat();
                float totalTol = totalWithTolerance(expensesMutable, value, tolerance);
                System.out.printf("Expenses: %.2f\n", totalTol);
                break;

            default:
                System.out.println("Invalid option");
        }

        sc.close();
    }

    public static double totalExpenses(List<Float> list) {
        double sum = 0;
        for (float n : list) {
            sum += n;
        }
        return sum;
    }

    public static float totalAbove(List<Float> list, float amount) {
        float sum = 0;
        for (float n : list) {
            if (n >= amount) {
                sum += n;
            }
        }
        return sum;
    }

    public static float totalWithTolerance(List<Float> list, float amount, float tolerance) {
        float min = amount - tolerance;
        float max = amount + tolerance;
        float sum = 0;

        for (float n : list) {
            if (n >= min && n <= max) {
                sum += n;
            }
        }
        return sum;
    }
}
