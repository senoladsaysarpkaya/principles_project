package entities;

public class Book {
    private static int NEXT_ID = 1;

    private int id;
    private String name;
    private String author;
    private String description;
    private String genre;
    private int noOfPages;
    private boolean isAvailable;

    public Book(String name, String author, String genre, String description, int noOfPages) {
        this.id = NEXT_ID;
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.description = description;
        this.noOfPages = noOfPages;
        this.isAvailable = true;

        NEXT_ID++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description;
    }

    public String getGenre() {
        return genre;
    }

    public int getNoOfPages() {
        return noOfPages;
    }

    public boolean available() {
        return isAvailable;
    }

    public void setAvailable(boolean value) {
        this.isAvailable = value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;

        Book b = (Book) o;
        return b.getName().equalsIgnoreCase(getName()) && b.getAuthor().equalsIgnoreCase(getAuthor());
    }
}
