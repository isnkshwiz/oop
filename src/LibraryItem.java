public abstract class LibraryItem {
    private String title;
    private String author;
    private String id; // unique id (for Book = ISBN)
    private boolean available;

    public LibraryItem(String title, String author, String id, boolean available) {
        setTitle(title);
        setAuthor(author);
        setId(id);
        this.available = available;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getId() { return id; }
    public boolean isAvailable() { return available; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be empty");
        this.title = title.trim();
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author cannot be empty");
        this.author = author.trim();
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID cannot be empty");
        this.id = id.trim();
    }

    public void setAvailable(boolean available) { this.available = available; }

    // POLYMORPHISM: child classes override this differently
    public abstract String printDetails();

    @Override
    public String toString() {
        return String.format("%s | %s | ID: %s | Available: %s", title, author, id, available);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LibraryItem other)) return false;
        return id.equalsIgnoreCase(other.id); // unique by ID
    }

    @Override
    public int hashCode() {
        return id.toLowerCase().hashCode();
    }
}
