package boundaries;

import controls.LibrarianLibrarySystem;
import entities.Book;
import exceptions.ProcessFailedException;

import java.util.Scanner;

public class LibrarianUI extends ProgramUI {
    private final LibrarianLibrarySystem librarianLibrarySystem;

    public LibrarianUI(LibrarianLibrarySystem librarySystem) {
        super(librarySystem);
        this.librarianLibrarySystem = librarySystem;
    }

    @Override
    public void printOptions() {
        super.printOptions();
        System.out.println("4- Add a new book to the System");
        System.out.println("5- Remove a book from the System");
        System.out.println("6- Confirm a User's Borrowed Book");
        System.out.println("7- Confirm a User's Returned Book");
        System.out.println("---------------------------");
    }

    @Override
    public void handleOption(int option) throws ProcessFailedException {
        if (option <= 3) {
            super.handleOption(option);
            return;
        }

        switch (option) {
            case 4:
                addBook();
                break;
            case 5:
                removeBook();
                break;
            case 6:
                confirmBorrow();
                break;
            case 7:
                confirmReturn();
                break;
            default:
                System.out.println("Option is invalid.");
                break;
        }
    }

    private void addBook() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter book name: ");
        String name = scanner.nextLine();

        System.out.print("Enter book author: ");
        String author = scanner.nextLine();

        System.out.print("Enter book genre: ");
        String genre = scanner.nextLine();

        System.out.print("Enter book description: ");
        String description = scanner.nextLine();

        System.out.print("Enter number of pages: ");
        int noOfPages = scanner.nextInt();

        System.out.print("Are you sure you want to add this book to the library? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            this.librarianLibrarySystem.addBook(name, author, genre, description, noOfPages);
            System.out.println("Book has been successfully added to the library.");
        } else {
            System.out.println("The book adding process is terminated.");
        }
    }

    private void removeBook() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Are you sure you want to remove the selected book from the library? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            Book removedBook = getSelectedBook();
            this.librarianLibrarySystem.removeBook(removedBook.getId());

            System.out.println("Book named \"" + removedBook.getName() + "\" has been successfully removed from the library.");
        } else {
            System.out.println("The book removing process is terminated.");
        }
    }

    private void confirmBorrow() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the user's username to confirm the borrowing of the book: ");
        String username = scanner.next();

        this.librarianLibrarySystem.confirmBorrow(username);
        System.out.println("User's borrowing of the book has been confirmed.");
    }

    private void confirmReturn() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the user's username to confirm its return: ");
        String username = scanner.next();

        this.librarianLibrarySystem.confirmReturn(username);
        System.out.println("User's returning of book has been confirmed.");
    }
}
