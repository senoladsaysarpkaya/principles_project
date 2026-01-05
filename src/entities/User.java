package entities;

import java.time.LocalDate;

public class User extends Person {
    private Borrow borrow;
    private LocalDate penaltyExpirationDate;

    public User(String username, String password) {
        super(username, password, false);
        this.borrow = null;
        this.penaltyExpirationDate = LocalDate.of(1970,1,1);
    }

    public boolean hasBorrow() {
        return this.borrow != null && this.getBorrow().isConfirmed();
    }

    public LocalDate getPenaltyExpirationDate() {
        return this.penaltyExpirationDate;
    }

    public Borrow getBorrow() {
        return this.borrow;
    }

    public void borrowBook(Book book) {
        this.borrow = new Borrow(book);
        this.borrow.getBorrowedBook().setAvailable(false);
    }

    public void confirmBorrowBook() {
        this.borrow.confirmBorrow();
    }

    public void returnBook() {
        this.borrow.returnBook();
    }

    public void confirmReturnBook() {
        if (this.getBorrow().isExpired()) {
            this.penaltyExpirationDate = LocalDate.now().plusDays(getBorrow().getPenaltyDays());
        }

        this.borrow.getBorrowedBook().setAvailable(true);
        this.borrow = null;
    }
}
