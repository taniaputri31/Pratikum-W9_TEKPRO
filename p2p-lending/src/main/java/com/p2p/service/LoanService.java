package com.p2p.service;

import com.p2p.domain.*;
import java.math.BigDecimal;

public class LoanService {

    public Loan createLoan(Borrower borrower, BigDecimal amount) {

        // =========================
        // VALIDASI borrower & amount
        // =========================
        validateBorrower(borrower);
        validateAmount(amount);

        // =========================
        // CREATE LOAN (domain object)
        // =========================
        Loan loan = new Loan();

        // =========================
        // BUSINESS ACTION (domain behavior)
        // =========================
        // step 4 refactor
        // Credit score >= 600 → APPROVED
        // Credit score < 600 → REJECTED
        if (borrower.getCreditScore() >= 600) {
            loan.approve();
        } else {
            loan.reject();
        }


        return loan;
    }

    // =========================
    // PRIVATE VALIDATION METHOD
    // =========================
    // step 2 refactor
    // Menggunakan domain behavior canApplyLoan()
    // agar service tidak tau detail validasi
    private void validateBorrower(Borrower borrower) {
        if (!borrower.canApplyLoan()) {
            throw new IllegalArgumentException("Borrower not verified");
        }
    }

    // Memastikan amount harus lebih dari 0
    // jika amount <= 0 maka lempar exception
    private void validateAmount(BigDecimal amount){
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }
}