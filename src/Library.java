public class Library {
    private String name;
    private String address;
    private int totalBooks;

    // Constructor
    public Library(String name, String address, int totalBooks) {
        this.name = name;
        this.address = address;
        this.totalBooks = totalBooks;
    }

    // Getters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public int getTotalBooks() { return totalBooks; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setTotalBooks(int totalBooks) { this.totalBooks = totalBooks; }

    // Method
    public void addBook() {
        totalBooks++;
    }

    public void printInfo() {
        System.out.println("Library: " + name + " | Address: " + address +
                " | Total books: " + totalBooks);
    }
}
