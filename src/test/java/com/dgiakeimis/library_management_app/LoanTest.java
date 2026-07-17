package com.dgiakeimis.library_management_app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class LoanTest {

    @Test
    void creatingLoanMarksBookUnavailableAndSetsFourteenDayDueDate() {
        Book book = createBook();
        Loan loan = new Loan(createStudent(), book);

        assertFalse(book.isAvailable());
        assertEquals(LocalDate.now().plusDays(14), loan.getDueDate());
        assertEquals(Loan.STATUS_ACTIVE, loan.getStatus());
        assertFalse(loan.isOverdue());
    }

    @Test
    void returningBookOnTimeCompletesLoanAndRestoresAvailability() {
        Book book = createBook();
        Loan loan = new Loan(createStudent(), book);

        loan.returnBook(LocalDate.now());

        assertTrue(loan.isReturned());
        assertTrue(book.isAvailable());
        assertEquals(Loan.STATUS_COMPLETED, loan.getStatus());
        assertEquals(0, loan.getOverdueDays());
    }

    @Test
    void activeLoanBecomesOverdueAfterDueDateAndCanStillBeReturned() {
        LocalDate today = LocalDate.now();
        Book book = createBook();
        Loan loan = new Loan(createStudent(), book);
        loan.setLoanDate(today.minusDays(20));
        loan.setDueDate(today.minusDays(5));

        assertTrue(loan.isOverdue());
        assertEquals(5, loan.getOverdueDays());
        assertEquals(Loan.STATUS_OVERDUE, loan.getStatus());

        loan.returnBook(today);

        assertTrue(loan.isReturned());
        assertTrue(book.isAvailable());
        assertEquals(Loan.STATUS_OVERDUE, loan.getStatus());
    }

    @Test
    void returningSameLoanTwiceIsRejected() {
        Loan loan = new Loan(createStudent(), createBook());
        loan.returnBook(LocalDate.now());

        assertThrows(IllegalStateException.class, () -> loan.returnBook(LocalDate.now()));
    }

    private Student createStudent() {
        return new Student(
                "Test",
                "Student",
                "2000-01-01",
                "6900000000",
                "student@example.com",
                "S100",
                "Computer Science");
    }

    private Book createBook() {
        return new Book(
                "978-0-13-468599-1",
                "Effective Java",
                "Joshua Bloch",
                "Addison-Wesley",
                2018,
                "Programming",
                true);
    }
}
