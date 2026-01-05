package entities;

import java.util.List;

public class PersonStorage {
    private static final List<Person> persons = List.of(
            new Person("Aslı", "123", true),
            new Person("Zeynep", "123", true),

            new User("AliBaran","12345"),
            new User("Öztürk", "1234"),
            new User("Bahri", "1234")
    );

    public List<Person> getPersonsAsList() {
        return persons;
    }

    public void add(Person person) {
        persons.add(person);
    }

    public void remove(Person person) {
        persons.remove(person);
    }

    public boolean contains(Person person) {
        return persons.contains(person);
    }
}
