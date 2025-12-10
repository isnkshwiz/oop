public class LibraryMember {
    private String name;
    private int memberId;
    private int borrowedBooks;

    // Constructor
    public LibraryMember(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = 0;
    }

    // Getters
    public String getName() { return name; }
    public int getMemberId() { return memberId; }
    public int getBorrowedBooks() { return borrowedBooks; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    // Methods
    public void borrowBook() {
        borrowedBooks++;
    }

    public void returnBook() {
        if (borrowedBooks > 0)
            borrowedBooks--;
    }

    public void printInfo() {
        System.out.println("Member: " + name +
                " | ID: " + memberId +
                " | Borrowed Books: " + borrowedBooks);
    }
}
