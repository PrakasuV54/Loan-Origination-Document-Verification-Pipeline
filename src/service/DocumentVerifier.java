package service;

import models.Document;

public class DocumentVerifier {

    public boolean verify(Document document) {
        boolean panValid = document.getPanNumber() != null && document.getPanNumber().length() == 10;
        boolean salarySlipValid = document.isSalarySlipSubmitted();
        return panValid && salarySlipValid;
    }
}