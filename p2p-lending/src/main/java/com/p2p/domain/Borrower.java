package com.p2p.domain;

public class Borrower {
    // Status verifikasi KYC
    private boolean verified;
    // Nilai credit score borrower
    private int creditScore;

    // Construcctor untuk inisialisasi data borrower
    public Borrower(boolean verified, int creditScore) {
        this.verified = verified;
        this.creditScore = creditScore;
    }

    // Getter untuk mengecek apakah borrower sudah verified 
    public boolean isVerified() {
        return verified;
    }

    // Getter untuk mengambil credit score
    public int getCreditScore() {
        return creditScore;
    }

    // =========================
    // DOMAIN BEHAVIOR (NEW)
    // =========================
    // step 2 refactor
    // Business logic pindah ke domain
    // agar service hanya jadi orchestration
    public boolean canApplyLoan() {
        return verified;
    }
}