public class Main {
    public static void main(String[] args) {

        Book b1 = new Book("Java Basics", "John Smith", "ISBN001", true);
        Book b2 = new Book("Data Structures", "Alice Brown", "ISBN002", false);

        LibraryMember m1 = new LibraryMember("Aruzhan", 101);
        LibraryMember m2 = new LibraryMember("Dias", 102);

        Library lib = new Library("City Library", "Abay St 15", 200);

        b1.printInfo();
        b2.printInfo();
        m1.printInfo();
        m2.printInfo();
        lib.printInfo();

        System.out.println("\nComparisons:");
        System.out.println("Same author? " + b1.getTitle().equals(b2.getTitle()));
        System.out.println("Library >100 books? " + (lib.getTotalBooks() > 100));

        m1.borrowBook();
        m1.printInfo();

        b2.setAvailable(true);
        b2.printInfo();
    }
}
