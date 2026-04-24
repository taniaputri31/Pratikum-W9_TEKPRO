package com.p2p.domain;

public class Loan {

    // Enum(daftar pilihan status yg boleh di pake) untuk loan
    public enum Status {
        PENDING, APPROVED, REJECTED
    }

    // menyimpan status loan saat ini
    private Status status;

    // Saat loan dibuat, status awal adalah PENDING
    public Loan() {
        this.status = Status.PENDING;
    }

    // Setter untuk mengubah status loan
    public void setStatus(Status status) {
        this.status = status;
    }

    // Getter untuk membaca status loan saar ini
    public Status getStatus() {
        return status;
    }

    // =========================
    // DOMAIN BEHAVIOR
    // =========================
    // step 3 refactor
    // Service tidak lagi set state langsung
    // domain mulai "rich"
    public void approve() {
        this.status = Status.APPROVED;
    }

    public void reject() {
        this.status = Status.REJECTED;
    }
}