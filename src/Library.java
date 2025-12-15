public class Library {
    private String name;
    private String address;
    private int totalBooks;

    public Library(String name, String address, int totalBooks) {
        this.name = name;
        this.address = address;
        this.totalBooks = totalBooks;
    }

    public int getTotalBooks() { return totalBooks; }

    public void addBook() { totalBooks++; }

    public void printInfo() {
        System.out.println(name + " | " + address +
                " | Books: " + totalBooks);
    }
}
