package controls;

import entities.Person;
import entities.PersonStorage;
import exceptions.ProcessFailedException;

public class AuthenticationSystem {
    private final PersonStorage personStorage;

    public AuthenticationSystem() {
        this.personStorage = new PersonStorage();
    }

    public Person authenticate(String username, String password) throws ProcessFailedException {
        for (Person person: personStorage.getPersonsAsList()) {
            if (username.equals(person.getUsername()) && password.equals(person.getPassword())) {
                return person;
            }
        }

        throw new ProcessFailedException("The username and/or the password do not match!");
    }
}
