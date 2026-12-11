import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

abstract class Worker {
    String name;
    final BigDecimal salaryRate;

    public Worker(String name, BigDecimal salaryRate) {
        this.name = name;
        this.salaryRate = salaryRate;
    }

    public abstract BigDecimal computePay();

    public String getName() {
        return name;
    }
}

class DailyWorker extends Worker {
    int noOfDays;

    public DailyWorker(String name, BigDecimal salaryRate, int noOfDays) {
        super(name, salaryRate);
        this.noOfDays = noOfDays;
    }

    @Override
    public BigDecimal computePay() {
        return salaryRate.multiply(BigDecimal.valueOf(noOfDays));
    }
}

class SalariedWorker extends Worker {
    

    public SalariedWorker(String name, BigDecimal salaryRate) {
        super(name, salaryRate);
    }

    @Override
    public BigDecimal computePay() {
        return salaryRate.multiply(BigDecimal.valueOf(40)); // Weekly pay for 40 hours
    }
}

public class WorkersApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Worker Payroll System Menu ---");
            System.out.println("1. Calculate Pay for Daily Worker");
            System.out.println("2. Calculate Pay for Salaried Worker");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            if (!scanner.hasNext()) {
                return;
            }
            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Enter a menu number.");
                choice = 0;
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            Worker worker = null;

            switch (choice) {
                case 1:
                    System.out.print("Enter Daily Worker Name: ");
                    String dailyWorkerName = scanner.nextLine();

                    System.out.print("Enter Daily Worker Salary Rate (per day): ");
                    BigDecimal dailyRate = scanner.nextBigDecimal();

                    System.out.print("Enter Number of Days Worked: ");
                    int daysWorked = scanner.nextInt();

                    if (dailyRate.signum() < 0 || daysWorked < 0) {
                        System.out.println("Rates and days must be non-negative.");
                        break;
                    }
                    worker = new DailyWorker(dailyWorkerName, dailyRate, daysWorked);
                    System.out.println("Daily Worker: " + worker.getName() +
                                       ", Weekly Pay: $" + worker.computePay().setScale(2, RoundingMode.HALF_UP).toPlainString());
                    break;

                case 2:
                    System.out.print("Enter Salaried Worker Name: ");
                    String salariedWorkerName = scanner.nextLine();

                    System.out.print("Enter Salaried Worker Salary Rate (per hour): ");
                    BigDecimal hourlyRate = scanner.nextBigDecimal();

                    System.out.print("Enter Actual Hours Worked: ");
                    int actualHours = scanner.nextInt();

                    if (hourlyRate.signum() < 0 || actualHours < 0) {
                        System.out.println("Rates and hours must be non-negative.");
                        break;
                    }
                    worker = new SalariedWorker(salariedWorkerName, hourlyRate);
                    System.out.println("Salaried Worker: " + worker.getName() +
                                       ", Weekly Pay: $" + worker.computePay().setScale(2, RoundingMode.HALF_UP).toPlainString());
                    break;

                case 3:
                    System.out.println("Exiting Payroll System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }
}
