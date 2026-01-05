package entities;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Borrow {
    private final int ALLOWED_DAYS = 30;
    private final int PENALTY_COEFFICIENT = 5;

    private final Book borrowedBook;
    private LocalDate expireDate;

    private boolean isConfirmed;
    private boolean isReturned;

    public Borrow(Book book) {
        this.borrowedBook = book;
        this.expireDate = LocalDate.now().plusDays(this.ALLOWED_DAYS);

        this.isConfirmed = false;
        this.isReturned = false;
    }

    public Book getBorrowedBook() {
        return borrowedBook;
    }

    public int daysToExpireDate() { return (int) ChronoUnit.DAYS.between(LocalDate.now(), this.expireDate); }

    public boolean isExpired() {
        return this.expireDate.isBefore(LocalDate.now());
    }

    public int getPenaltyDays() {
        if (!isExpired()) return 0;

        return (int) (ChronoUnit.DAYS.between(this.expireDate, LocalDate.now()) * this.PENALTY_COEFFICIENT);
    }

    public void confirmBorrow() {
        this.isConfirmed = true;
    }

    public void returnBook() {
        this.isReturned = true;
    }

    public boolean isConfirmed() {
        return this.isConfirmed;
    }

    public boolean isReturned() {
        return this.isReturned;
    }
}
