package boundaries;

import controls.AuthenticationSystem;
import controls.LibrarianLibrarySystem;
import controls.UserLibrarySystem;
import entities.Person;
import entities.User;
import exceptions.ProcessFailedException;

import java.util.Scanner;

public class IntroductionUI {
    private final AuthenticationSystem authenticator;
    private Person authenticatedPerson;

    public IntroductionUI() {
        authenticator = new AuthenticationSystem();
        authenticatedPerson = null;
    }

    public void welcome() {
        System.out.println("Welcome to the library system!\nPlease enter your credentials to proceed:");
    }

    public void notify(String message) {
        System.out.println(message);
    }

    public void authenticate() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Username: ");
            String username = scanner.next();

            System.out.print("Password: ");
            String password = scanner.next();

            try {
                authenticatedPerson = authenticator.authenticate(username, password);
                break;
            } catch (ProcessFailedException ex) {
                notify(ex.getMessage());
            }
        }
    }

    public ProgramUI createProgramUI() {
        if (authenticatedPerson == null) throw new ProcessFailedException("User is not authenticated.");

        if (authenticatedPerson.isLibrarian()) {
            return new LibrarianUI(new LibrarianLibrarySystem());
        } else {
            return new UserUI(new UserLibrarySystem((User) authenticatedPerson));
        }
    }
}
