package boundaries;

import controls.LibrarySystem;
import entities.Book;
import exceptions.ProcessFailedException;

import java.util.List;
import java.util.Scanner;

public abstract class ProgramUI {
    private final LibrarySystem librarySystem;
    private Book selectedBook;

    public ProgramUI(LibrarySystem librarySystem) {
        this.librarySystem = librarySystem;
    }

    public Book getSelectedBook() {
        Book temp = this.selectedBook;
        this.selectedBook = null;

        return temp;
    }

    public void notify(String message) {
        System.out.println(message);
    }

    public void startProgram() {
        while (true) {
            printOptions();
            int option = getOption();

            try {
                if (option == 0) {
                    System.out.println("The application is being closed...");;
                    break;
                }

                handleOption(option);
            } catch (ProcessFailedException ex) {
                notify(ex.getMessage());
            }
        }
    }

    public int getOption() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your option: ");

        return scanner.nextInt();
    }

    public void printOptions() {
        System.out.println("-------------------------");
        System.out.println("0- Close the application");
        System.out.println("1- View books");
        System.out.println("2- Search for books");
        System.out.println("3- Select a book");
    }

    public void handleOption(int option) throws ProcessFailedException {
        switch (option) {
            case 1:
                System.out.println("Displaying all books in the library:");
                printBooks(librarySystem.getBooks());
                break;
            case 2:
                searchABook();
                break;
            case 3:
                selectABook();
                break;
        }
    }

    private void printBooks(List<Book> books) {
        System.out.println("-------------------------");

        for (Book book: books) {
            System.out.println("Book ID: " + book.getId());
            System.out.println("Book name: " + book.getName());
            System.out.println("Book author: " + book.getAuthor());
            System.out.println("Book genre: " + book.getGenre());
            System.out.println("-------------------------");
        }
    }

    private void searchABook() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your search query: ");
        String query = scanner.nextLine();

        List<Book> results = librarySystem.getBooksByQuery(query);

        System.out.println("Displaying the matching books in the library:");
        printBooks(results);
    }

    private void selectABook() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the ID of the book you want to select: ");
        int id = scanner.nextInt();

        Book selectedBook = librarySystem.selectBookById(id);

        System.out.println("Info of the selected book:");
        System.out.println("-------------------------");
        System.out.println("Book ID: " + selectedBook.getId());
        System.out.println("Book name: " + selectedBook.getName());
        System.out.println("Book author: " + selectedBook.getAuthor());
        System.out.println("Book genre: " + selectedBook.getGenre());
        System.out.println("Book description: " + selectedBook.getDescription());
        System.out.println("Number of pages: " + selectedBook.getNoOfPages());
        System.out.println("Is Available?: " + (selectedBook.available() ? "Yes" : "No"));
        System.out.println("-------------------------");

        this.selectedBook = selectedBook;
    }
}
