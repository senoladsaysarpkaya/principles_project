package controls;

import entities.*;
import exceptions.ProcessFailedException;

public class LibrarianLibrarySystem extends LibrarySystem {
    private final PersonStorage personStorage;

    public LibrarianLibrarySystem() {
        this.personStorage = new PersonStorage();
    }

    public void addBook(String name, String author, String genre, String description, int noOfPages) throws ProcessFailedException {
        Book book = new Book(
                name,
                author,
                genre,
                description,
                noOfPages
        );

        if(this.bookStorage.contains(book)) throw new ProcessFailedException("The book already exists in the library.");

        this.bookStorage.add(book);
    }

    public void removeBook(int id) throws ProcessFailedException {
        for (Book book: this.bookStorage.getBooksAsList()) {
            if (book.getId() == id) {
                if (!book.available()) throw new ProcessFailedException("Book is not available.");

                this.bookStorage.remove(book);
                return;
            }
        }

        throw new ProcessFailedException("Book is not in the library.");
    }

    public void confirmBorrow(String username) throws ProcessFailedException {
        User user = userByUsername(username);

        if (!(user.hasBorrow())) throw new ProcessFailedException("The user " + user.getUsername() +  " does not have a borrow request.");

        user.confirmBorrowBook();
    }

    public void confirmReturn(String username) throws ProcessFailedException {
        User user = userByUsername(username);

        if (!(user.hasBorrow())) throw new ProcessFailedException("The user " + user.getUsername() +  " does not have a borrowed book.");
        if (!(user.getBorrow().isConfirmed())) throw new ProcessFailedException("Borrow of the user " + user.getUsername() +  " is not confirmed by a librarian.");
        if (!(user.getBorrow().isReturned())) throw new ProcessFailedException("The user " + user.getUsername() +  " has not activated the return function for the borrowed book via the system.");

        user.confirmReturnBook();
    }

    private User userByUsername(String username) {
        for (Person p : personStorage.getPersonsAsList()) {
            if (p instanceof User user) {
                if (user.getUsername().equals(username)) return user;
            }
        }

        throw new ProcessFailedException("User is not found.");
    }
}
