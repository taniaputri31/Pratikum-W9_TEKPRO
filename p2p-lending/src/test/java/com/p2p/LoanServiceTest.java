package com.p2p;

import com.p2p.domain.*;
import com.p2p.service.LoanService;
// import library JUnit untuk test, tanpa ini kita gabisa pake @Test
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
// tipe data yg dipake buat angka uang(lebih presisi daripada double/int)
import java.math.BigDecimal;
// Menggunakan library Log4j untuk mencatat aktivitas test
import org.apache.logging.log4j.Logger;
// LogManager digunakan untuk membuat objek logger
import org.apache.logging.log4j.LogManager;

public class LoanServiceTest {


    // =========================
    // SHARED SETUP
    // =========================
    // service untuk pengajuan loan
    // sebelum : LoanService dipakai di semua test
    // sesudah : tidak perlu dibuat ulang di setiap test
    LoanService loanService = new LoanService();

    // Logger untuk mencatat aktivitas test
    private static final Logger logger = LogManager.getLogger(LoanServiceTest.class);

    // TC-01
    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
        // =========================
        // Arrange
        // =========================
        // Borrower belum lolos proses KYC
        Borrower borrower = new Borrower(false, 700);
        // amount = jumlah pinjaman, valid
        BigDecimal amount = BigDecimal.valueOf(1000);
        // =========================
        // Act & Assert
        // =========================
        // Memastikan sistem melempar exception
        // ketika borrower belum terverifikasi
        logger.info("TC-01: Menguji penolakan loan ketika borrower belum verified");
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
        // jika baris ini tercatat di log = artinya test berhasil
        logger.info("TC-01: PASSED - Exception berhasil dilempar");
    }

    // TC-02
    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
       // =========================
       // Arrange
       // =========================
       // Borrower sudah verified (valid)
       Borrower borrower = new Borrower(true, 700);
       // Amount tidak valid
       BigDecimal amount = BigDecimal.valueOf(0);

       // =========================
       // Act & Assert
       // =========================
       // Memastikan sistem melempar exception
       // ketika amount tidak valid (0 atau minus)
       logger.info("TC-02: Menguji penolakan loan ketika amount tidak valid");
       assertThrows(IllegalArgumentException.class, () -> {
           loanService.createLoan(borrower, amount);
       });
       logger.info("TC-02: PASSED - Exception berhasil dilempar");
    }

    // TC-03
    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {
       // =========================
       // Arrange
       // =========================
       Borrower borrower = new Borrower(true, 800);
       BigDecimal amount = BigDecimal.valueOf(1000);

       // =========================
       // Act
       // =========================
       // Borrower mencoba mengajukan loan
       // dengan credit score tinggi
       logger.info("TC-03: Menguji persetujuan loan ketika credit score tinggi");
       Loan loan = loanService.createLoan(borrower, amount);

       // =========================
       // Assert
       // =========================
       // Memastikan loan disetujui
       // karena credit score >= 600
       assertEquals(Loan.Status.APPROVED, loan.getStatus());
       logger.info("TC-03: PASSED - Loan berhasil disetujui");
    }

    // TC-04
    @Test
    void shouldRejectLoanWhenCreditScoreLow() {
         // =========================
         // Arrange
         // =========================
         Borrower borrower = new Borrower(true, 500);
         BigDecimal amount = BigDecimal.valueOf(1000);
    
         // =========================
         // Act
         // =========================
         // Borrower mencoba mengajukan loan
         // dengan credit score rendah
         logger.info("TC-04: Menguji penolakan Loan ketika credit score rendah");
         Loan loan = loanService.createLoan(borrower, amount);
         // =========================
         // Assert
         // =========================
         // Memastikan loan ditolak
         // karena credit score < 600
         assertEquals(Loan.Status.REJECTED, loan.getStatus());
         logger.info("TC-04: PASSED - Loan berhasil ditolak");

    }
}