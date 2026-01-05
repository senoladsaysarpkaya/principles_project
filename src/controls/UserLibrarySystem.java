package controls;

import entities.Book;
import entities.Borrow;
import entities.User;

import exceptions.ProcessFailedException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class UserLibrarySystem extends LibrarySystem {
    private final User currentUser;

    public UserLibrarySystem(User user) {
        this.currentUser = user;
    }

    public void borrowBook(Book book) throws ProcessFailedException {
        if (book == null) throw new ProcessFailedException("No book is selected.");
        if (!(book.available())) throw new ProcessFailedException("The book is not available.");

        if (this.currentUser.hasBorrow()) throw new ProcessFailedException("There is already a borrowed book.");
        if (ChronoUnit.DAYS.between(this.currentUser.getPenaltyExpirationDate(), LocalDate.now()) <= 0) {
            throw new ProcessFailedException(
                "You have been penalized for not returning the book you borrowed in expected time.\n" +
                "You can't borrow a book until your penalty ends.\n" +
                "Penalty ends in " + this.currentUser.getPenaltyExpirationDate()
            );
        }

        this.currentUser.borrowBook(book);
    }

    public void returnBook() throws ProcessFailedException {
        if (!(this.currentUser.hasBorrow())) throw new ProcessFailedException("There is no book to be returned.");

        this.currentUser.returnBook();
    }

    public Borrow getBorrow() {
        return this.currentUser.getBorrow();
    }
}
