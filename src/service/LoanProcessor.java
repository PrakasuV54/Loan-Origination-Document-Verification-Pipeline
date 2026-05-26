package service;

import factory.LoanStrategyFactory;
import models.LoanApplication;
import models.LoanStatus;
import observer.NotificationService;
import strategy.EligibilityStrategy;

public class LoanProcessor {

    private final DocumentVerifier verifier;
    private final NotificationService notificationService;

    public LoanProcessor(DocumentVerifier verifier, NotificationService notificationService) {
        this.verifier = verifier;
        this.notificationService = notificationService;
    }

    public void processLoan(LoanApplication application) {
        System.out.println("Loan Application Submitted");

        boolean verified = verifier.verify(application.getDocument());

        if (!verified) {
            application.setStatus(LoanStatus.REJECTED);
            notificationService.notifyUsers("Loan Rejected due to invalid documents");
            System.out.println("Final Status: " + application.getStatus());
            return;
        }

        application.setStatus(LoanStatus.VERIFIED);

        EligibilityStrategy strategy = LoanStrategyFactory.getStrategy(application.getLoanType());
        boolean eligible = strategy.checkEligibility(application.getCustomer(), application.getLoanAmount());

        if (eligible) {
            application.setStatus(LoanStatus.APPROVED);
            notificationService.notifyUsers("Loan Approved Successfully");
        } else {
            application.setStatus(LoanStatus.REJECTED);
            notificationService.notifyUsers("Loan Rejected due to eligibility failure");
        }

        System.out.println("Final Status: " + application.getStatus());
    }
}