package school.library;

public class Book {
    private String id;
    private String title;
    private String author;
    private boolean available = true;

    public Book(String id, String title, String author) {
        this.id = id; this.title = title; this.author = author;
    }
    public String getTitle() { return title; }
    public boolean isAvailable() { return available; }
    public void borrow() { available = false; }
    public void returnBook() { available = true; }
}
