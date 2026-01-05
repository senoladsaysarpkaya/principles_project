package entities;

public class Person {
    private final String username;
    private final String password;
    private final boolean isLibrarian;

    public Person(String username, String password, boolean isLibrarian) {
        this.username = username;
        this.password = password;
        this.isLibrarian = isLibrarian;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public boolean isLibrarian() { return isLibrarian; }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof Person)) return false;

        Person p = (Person) o;
        return p.getUsername().equals(getUsername()) && p.getPassword().equals(getPassword());
    }
}
