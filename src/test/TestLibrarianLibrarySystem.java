package test;

import controls.LibrarianLibrarySystem;
import entities.Book;
import entities.BookStorage;
import exceptions.ProcessFailedException;

public class TestLibrarianLibrarySystem {
    public static void main(String[] args) {
        // This class is created for testing correctness of LibrarianLibrarySystem.

        LibrarianLibrarySystem librarySystem = new LibrarianLibrarySystem();
        BookStorage bookStorage = new BookStorage();
        Book bookFromLibrary = bookStorage.getBooksAsList().getFirst();
        Book newBook = new Book(
                "Do Androids Dream of Electric Sheep?",
                "Philip K. Dick",
                "Cyberpunk",
                "Do Androids Dream of Electric Sheep? (retrospectively titled Blade Runner: Do Androids Dream of Electric Sheep? in some later printings) is a 1968 dystopian science fiction novel by American writer Philip K. Dick. It is set in a post-apocalyptic San Francisco, where Earth's life has been greatly damaged by a nuclear global war. The main plot follows Rick Deckard, a bounty hunter who has to \"retire\" (a euphemism for kill) six escaped Nexus-6 model androids, while a secondary plot follows John Isidore, a man of sub-par IQ who aids the fugitive androids.",
                210
        );


        // Test-1: Adding a new book to library:
        try {
            librarySystem.addBook(
                    newBook.getName(),
                    newBook.getAuthor(),
                    newBook.getGenre(),
                    newBook.getDescription(),
                    newBook.getNoOfPages()
            );

            if (librarySystem.getBooks().contains(newBook)) {
                System.out.println("Test-1 passed successfully!");
            } else {
                System.out.println("Test-1 failed.");
            }

        } catch (ProcessFailedException ex) {
            System.out.println(ex.getMessage());
            System.out.println("Test-1 failed.");
        } finally {
            restoreState(librarySystem, bookStorage, bookFromLibrary, newBook);
        }

        System.out.println("------------------------------");

        // Test-2: Adding an existing book to library.
        try {
            librarySystem.addBook(
                    bookFromLibrary.getName(),
                    bookFromLibrary.getAuthor(),
                    bookFromLibrary.getGenre(),
                    bookFromLibrary.getDescription(),
                    bookFromLibrary.getNoOfPages()
            );

            // If the function did not throw an exception, test is failed.
            System.out.println("Test-2 failed.");
        } catch (ProcessFailedException ex) {
            System.out.println(ex.getMessage());
            System.out.println("Test-2 passed successfully!");
        } finally {
            restoreState(librarySystem, bookStorage, bookFromLibrary, newBook);
        }

        System.out.println("------------------------------");

        // Test-3: Removing an available book from library.
        try {
            librarySystem.removeBook(bookFromLibrary.getId());

            System.out.println("Test-3 passed successfully!");
        } catch (ProcessFailedException ex) {
            System.out.println(ex.getMessage());
            System.out.println("Test-3 failed.");
        } finally {
            restoreState(librarySystem, bookStorage, bookFromLibrary, newBook);
        }

        System.out.println("------------------------------");

        // Test-4: Removing an unavailable book from library:
        try {
            bookFromLibrary.setAvailable(false);

            librarySystem.removeBook(bookFromLibrary.getId());

            // If the function did not throw an exception, test is failed.
            System.out.println("Test-4 failed.");
        } catch (ProcessFailedException ex) {
            System.out.println(ex.getMessage());
            System.out.println("Test-4 passed successfully!");
        } finally {
            restoreState(librarySystem, bookStorage, bookFromLibrary, newBook);
        }

        System.out.println("------------------------------");

        // Test-5: Removing a non-existing book from library:
        try {
            librarySystem.removeBook(newBook.getId());

            // If the function did not throw an exception, test is failed.
            System.out.println("Test-5 failed.");
        } catch (ProcessFailedException ex) {
            System.out.println(ex.getMessage());
            System.out.println("Test-5 passed successfully!");
        } finally {
            restoreState(librarySystem, bookStorage, bookFromLibrary, newBook);
        }

        System.out.println("------------------------------");
    }

    public static void restoreState(LibrarianLibrarySystem librarySystem, BookStorage bookStorage, Book bookFromLibrary, Book newBook) {
        librarySystem = new LibrarianLibrarySystem();
        bookStorage = new BookStorage();
        bookFromLibrary = bookStorage.getBooksAsList().getFirst();
        newBook = new Book(
                "Do Androids Dream of Electric Sheep?",
                "Philip K. Dick",
                "Cyberpunk",
                "Do Androids Dream of Electric Sheep? (retrospectively titled Blade Runner: Do Androids Dream of Electric Sheep? in some later printings) is a 1968 dystopian science fiction novel by American writer Philip K. Dick. It is set in a post-apocalyptic San Francisco, where Earth's life has been greatly damaged by a nuclear global war. The main plot follows Rick Deckard, a bounty hunter who has to \"retire\" (a euphemism for kill) six escaped Nexus-6 model androids, while a secondary plot follows John Isidore, a man of sub-par IQ who aids the fugitive androids.",
                210
        );
    }
}
