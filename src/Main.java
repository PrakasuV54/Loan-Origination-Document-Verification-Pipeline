import java.util.Scanner;

import models.Customer;
import models.Document;
import models.LoanApplication;
import models.LoanType;
import observer.CustomerNotifier;
import observer.NotificationService;
import service.DocumentVerifier;
import service.LoanProcessor;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Customer ID:");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Customer Name:");
        String name = scanner.nextLine();

        System.out.println("Enter Salary:");
        double salary = scanner.nextDouble();

        System.out.println("Enter Credit Score:");
        int creditScore = scanner.nextInt();
        scanner.nextLine();

        Customer customer = new Customer(
                customerId,
                name,
                salary,
                creditScore
        );

        System.out.println("Enter PAN Number:");
        String panNumber = scanner.nextLine();

        System.out.println("Salary Slip Submitted? (true/false):");
        boolean salarySlip = scanner.nextBoolean();

        Document document = new Document(
                panNumber,
                salarySlip
        );

        System.out.println("Enter Application ID:");
        int applicationId = scanner.nextInt();

        System.out.println("Enter Loan Amount:");
        double loanAmount = scanner.nextDouble();

        System.out.println("Select Loan Type:");
        System.out.println("1. HOME LOAN");
        System.out.println("2. PERSONAL LOAN");

        int choice = scanner.nextInt();

        LoanType loanType;

        if (choice == 1) {
            loanType = LoanType.HOME_LOAN;
        } else {
            loanType = LoanType.PERSONAL_LOAN;
        }

        LoanApplication application = new LoanApplication(
                applicationId,
                customer,
                document,
                loanType,
                loanAmount
        );

        NotificationService notificationService = new NotificationService();
        notificationService.addObserver(new CustomerNotifier());

        LoanProcessor processor = new LoanProcessor(
                new DocumentVerifier(),
                notificationService
        );

        processor.processLoan(application);

        scanner.close();
    }
}