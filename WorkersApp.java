import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.NoSuchElementException;
import java.util.Scanner;

abstract class Worker {
    private final String name;
    final BigDecimal salaryRate;

    public Worker(String name, BigDecimal salaryRate) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Enter a worker name.");
        }
        if (salaryRate == null || salaryRate.signum() < 0) {
            throw new IllegalArgumentException("Enter a non-negative pay rate.");
        }
        this.name = name.strip();
        this.salaryRate = salaryRate;
    }

    public abstract BigDecimal computePay();

    public String getName() {
        return name;
    }
}

class DailyWorker extends Worker {
    private final int days;

    public DailyWorker(String name, BigDecimal salaryRate, int days) {
        super(name, salaryRate);
        if (days < 0) {
            throw new IllegalArgumentException("Days worked must be non-negative.");
        }
        this.days = days;
    }

    @Override
    public BigDecimal computePay() {
        return salaryRate.multiply(BigDecimal.valueOf(days));
    }
}

class SalariedWorker extends Worker {
    public SalariedWorker(String name, BigDecimal salaryRate) {
        super(name, salaryRate);
    }

    @Override
    public BigDecimal computePay() {
        return salaryRate.multiply(BigDecimal.valueOf(40));
    }
}

public class WorkersApp {
    private static String readLine(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextLine().strip();
    }

    private static Worker readWorker(Scanner input, boolean daily) {
        String name = readLine(input, "Worker name: ");
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Enter a worker name.");
        }
        String unit = daily ? "day" : "hour";
        String amount = readLine(input, "Pay rate per " + unit + ": ");
        if (!amount.matches("[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)")) {
            throw new IllegalArgumentException("Enter a decimal pay rate, for example 85.50.");
        }
        BigDecimal rate = new BigDecimal(amount);
        if (rate.signum() < 0) {
            throw new IllegalArgumentException("Enter a non-negative pay rate.");
        }
        String quantity = daily ? "days" : "actual hours";
        int worked;
        try {
            worked = Integer.parseInt(readLine(input, "Number of " + quantity + " worked: "));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Enter a whole number of " + quantity + ".");
        }
        if (worked < 0) {
            throw new IllegalArgumentException("Enter a non-negative number of " + quantity + ".");
        }
        return daily ? new DailyWorker(name, rate, worked) : new SalariedWorker(name, rate);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n--- Worker Payroll System Menu ---");
                System.out.println("1. Calculate Pay for Daily Worker");
                System.out.println("2. Calculate Pay for Salaried Worker");
                System.out.println("3. Exit");
                String choice = readLine(input, "Enter your choice: ");
                if (choice.equals("3")) {
                    System.out.println("Exiting Payroll System. Goodbye!");
                    return;
                }
                if (!choice.equals("1") && !choice.equals("2")) {
                    System.out.println("Choose 1, 2, or 3.");
                    continue;
                }
                boolean daily = choice.equals("1");
                try {
                    Worker worker = readWorker(input, daily);
                    BigDecimal pay = worker.computePay().setScale(2, RoundingMode.HALF_UP);
                    String kind = daily ? "Daily Worker" : "Salaried Worker";
                    System.out.println(kind + ": " + worker.getName() + ", Weekly Pay: $" + pay.toPlainString());
                } catch (IllegalArgumentException error) {
                    System.out.println(error.getMessage());
                }
            }
        } catch (NoSuchElementException endOfInput) {
            System.out.println("\nInput ended. Closing payroll.");
        }
    }
}
