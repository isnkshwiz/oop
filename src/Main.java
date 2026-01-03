import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library("City Library", "Abay St 15");

        // Initial data pool
        lib.addItem(new Book("Java Basics", "John Smith", "ISBN001", true, 250));
        lib.addItem(new Book("Data Structures", "Alice Brown", "ISBN002", false, 500));
        lib.addItem(new EBook("Clean Code (E)", "Robert Martin", "EID100", true, 3.5));

        lib.addMember(new LibraryMember("Aruzhan", 101));
        lib.addMember(new LibraryMember("Dias", 102));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== " + lib + " ===");
            System.out.println("1) Show all items");
            System.out.println("2) Search by title");
            System.out.println("3) Filter available items");
            System.out.println("4) Sort items by title");
            System.out.println("5) Borrow item");
            System.out.println("6) Return item");
            System.out.println("7) Show members");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> showItems(lib.getItems());
                case "2" -> {
                    System.out.print("Keyword: ");
                    String kw = sc.nextLine();
                    showItems(lib.searchByTitle(kw));
                }
                case "3" -> showItems(lib.filterAvailable(true));
                case "4" -> showItems(lib.sortByTitle());
                case "5" -> {
                    System.out.print("Enter item ID: ");
                    String itemId = sc.nextLine();
                    System.out.print("Enter member ID: ");
                    int memberId = Integer.parseInt(sc.nextLine());
                    System.out.println(lib.borrow(itemId, memberId) ? "Borrowed successfully." : "Borrow failed.");
                }
                case "6" -> {
                    System.out.print("Enter item ID: ");
                    String itemId = sc.nextLine();
                    System.out.print("Enter member ID: ");
                    int memberId = Integer.parseInt(sc.nextLine());
                    System.out.println(lib.returnItem(itemId, memberId) ? "Returned successfully." : "Return failed.");
                }
                case "7" -> {
                    for (LibraryMember m : lib.getMembers()) {
                        System.out.println(m);
                    }
                }
                case "0" -> {
                    System.out.println("Bye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void showItems(List<LibraryItem> items) {
        if (items.isEmpty()) {
            System.out.println("(no results)");
            return;
        }
        for (LibraryItem item : items) {
            // POLYMORPHISM: prints different details depending on type (Book vs EBook)
            System.out.println(item.printDetails());
        }
    }
}
