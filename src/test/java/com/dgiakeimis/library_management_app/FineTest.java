package com.dgiakeimis.library_management_app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class FineTest {

    @Test
    void fineUsesOverdueDaysAndCanBePaid() {
        LocalDate today = LocalDate.now();
        Loan loan = createLoan();
        loan.setLoanDate(today.minusDays(20));
        loan.setDueDate(today.minusDays(4));
        loan.returnBook(today);

        Fine fine = new Fine(loan);

        assertEquals(4.0, fine.getAmount());
        assertEquals("Test Student", fine.getStudentName());
        assertEquals(Fine.STATUS_PENDING, fine.getStatus());

        fine.payFine();

        assertEquals(Fine.STATUS_PAID, fine.getStatus());
    }

    @Test
    void fineIsCappedAtTenEurosAndNeverNegative() {
        LocalDate today = LocalDate.now();
        Loan loan = createLoan();
        loan.setLoanDate(today.minusDays(40));
        loan.setDueDate(today.minusDays(20));
        loan.returnBook(today);

        Fine fine = new Fine(loan);

        assertEquals(10.0, fine.getAmount());
        assertEquals(0.0, fine.calculateFine(-3));
    }

    private Loan createLoan() {
        Student student = new Student(
                "Test",
                "Student",
                "2000-01-01",
                "6900000000",
                "student@example.com",
                "S100",
                "Computer Science");
        Book book = new Book(
                "978-0-13-468599-1",
                "Effective Java",
                "Joshua Bloch",
                "Addison-Wesley",
                2018,
                "Programming",
                true);
        return new Loan(student, book);
    }
}
