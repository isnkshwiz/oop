public class Main {
    public static void main(String[] args) {

        // Creating Books
        Book b1 = new Book("Java Basics", "John Smith", "ISBN001", true);
        Book b2 = new Book("Data Structures", "Alice Brown", "ISBN002", false);

        // Creating Members
        LibraryMember m1 = new LibraryMember("Aruzhan", 101);
        LibraryMember m2 = new LibraryMember("Dias", 102);

        // Creating Library
        Library lib = new Library("City Library", "Abay Street 15", 200);

        // Output objects
        b1.printInfo();
        b2.printInfo();
        m1.printInfo();
        m2.printInfo();
        lib.printInfo();

        // Compare objects
        System.out.println("\n--- Comparison ---");
        System.out.println("b1 and b2 have same author? " +
                b1.getAuthor().equals(b2.getAuthor()));

        System.out.println("m1 and m2 have same name? " +
                m1.getName().equals(m2.getName()));

        System.out.println("Library has more than 100 books? " +
                (lib.getTotalBooks() > 100));

        // Use methods
        m1.borrowBook();
        m1.borrowBook();
        m1.printInfo();

        b2.setAvailable(true);
        b2.printInfo();
    }
}
