import java.util.ArrayList;
import java.util.List;

public class LibraryMember extends Person {
    private int id;
    private List<LibraryItem> borrowedItems = new ArrayList<>();

    public LibraryMember(String name, int id) {
        super(name);
        if (id <= 0) throw new IllegalArgumentException("ID must be positive");
        this.id = id;
    }

    public int getId() { return id; }
    public List<LibraryItem> getBorrowedItems() { return borrowedItems; }

    public void borrowItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    public boolean returnItemById(String itemId) {
        return borrowedItems.removeIf(i -> i.getId().equalsIgnoreCase(itemId));
    }

    @Override
    public String role() {
        return "LibraryMember";
    }

    @Override
    public String toString() {
        return getName() + " | ID: " + id + " | Borrowed: " + borrowedItems.size();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LibraryMember other)) return false;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

