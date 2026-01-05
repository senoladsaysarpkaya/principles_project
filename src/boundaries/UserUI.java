package boundaries;

import controls.UserLibrarySystem;

import entities.Borrow;
import exceptions.ProcessFailedException;

import java.time.LocalDate;
import java.util.Scanner;

public class UserUI extends ProgramUI {
    private final UserLibrarySystem userLibrarySystem;

    public UserUI(UserLibrarySystem librarySystem) {
        super(librarySystem);
        this.userLibrarySystem = librarySystem;
    }

    @Override
    public void printOptions() {
        super.printOptions();
        System.out.println("4- Borrow Book");
        System.out.println("5- Return Book");
        System.out.println("6- See borrowed book details");
        System.out.println("---------------------------");
    }

    @Override
    public void startProgram() {
        printBorrowedBookDetails();
        super.startProgram();
    }

    @Override
    public void handleOption(int option) throws ProcessFailedException {
        if (option <= 3) {
            super.handleOption(option);
            return;
        }

        switch (option) {
            case 4:
                borrowBook();
                break;
            case 5:
                returnBook();
                break;
            case 6:
                printBorrowedBookDetails();
                break;
            default:
                System.out.println("Option is invalid.");
                break;
        }
    }

    private void borrowBook() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Are you sure to borrow the selected book? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            userLibrarySystem.borrowBook(getSelectedBook());
            System.out.println("The book is borrowed.");
        } else {
            System.out.println("The borrow process is terminated.");
        }
    }

    private void returnBook() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Are you sure you want to return the borrowed book? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            userLibrarySystem.returnBook();
            System.out.println("The book has been returned successfully.");
        } else {
            System.out.println("The return process is terminated.");
        }
    }

    private void printBorrowedBookDetails() {
        Borrow currentBorrow = userLibrarySystem.getBorrow();

        if (currentBorrow == null) {
            System.out.println("There is no borrowed book.");
            return;
        }

        if (!(currentBorrow.isConfirmed())) {
            System.out.println("You have a borrowed book but it is not confirmed by librarian.");
            System.out.println("Borrowed book name: " + currentBorrow.getBorrowedBook().getName());
            return;
        }

        System.out.println("You have a borrowed book named " + currentBorrow.getBorrowedBook().getName());

        if (currentBorrow.isExpired()) {
            System.out.println("The borrowing period has been expired " + ( -1 * currentBorrow.daysToExpireDate()) + " days ago.\n" +
                    "You are be penalized by " + currentBorrow.getPenaltyDays() + " day(s).");
        } else {
            System.out.println("Expiration date of the borrowed book is "+ LocalDate.now().plusDays(currentBorrow.daysToExpireDate()) +
                    "\nYou have " + currentBorrow.daysToExpireDate() + " day(s) before you are required to return the book.");
        }
    }
}
