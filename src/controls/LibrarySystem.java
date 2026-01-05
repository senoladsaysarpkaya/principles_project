package controls;

import entities.*;
import exceptions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class LibrarySystem {
    protected final BookStorage bookStorage;

    public LibrarySystem() {
        this.bookStorage = new BookStorage();
    }

    public List<Book> getBooks() {
        return bookStorage.getBooksAsList();
    }

    public List<Book> getBooksByQuery(String query) {
        List<Book> matchingBooks = new ArrayList<>();

        query = query.toLowerCase(Locale.ROOT);

        for (Book book: bookStorage.getBooksAsList()) {
            if (book.getName().toLowerCase(Locale.ROOT).contains(query) ||
                book.getAuthor().toLowerCase(Locale.ROOT).contains(query) ||
                book.getGenre().toLowerCase(Locale.ROOT).contains(query)
            ) {
                matchingBooks.add(book);
            }
        }

        return matchingBooks;
    }

    public Book selectBookById(int id) throws ProcessFailedException {
        for (Book book: bookStorage.getBooksAsList()) {
            if (book.getId() == id) return book;
        }

        throw new ProcessFailedException("A book with this ID is not found on the library.");
    }
}
