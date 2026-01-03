public class Book extends LibraryItem implements Comparable<Book> {
    private int pages;

    public Book(String title, String author, String isbn, boolean available, int pages) {
        super(title, author, isbn, available);
        setPages(pages);
    }

    public int getPages() { return pages; }

    public void setPages(int pages) {
        if (pages <= 0) throw new IllegalArgumentException("Pages must be > 0");
        this.pages = pages;
    }

    @Override
    public String printDetails() {
        return "BOOK -> " + toString() + " | Pages: " + pages;
    }

    @Override
    public int compareTo(Book other) {
        return this.getTitle().compareToIgnoreCase(other.getTitle());
    }
}

