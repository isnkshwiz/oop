import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Library {
    private String name;
    private String address;

    private List<LibraryItem> items = new ArrayList<>();
    private List<LibraryMember> members = new ArrayList<>();

    public Library(String name, String address) {
        setName(name);
        setAddress(address);
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<LibraryItem> getItems() { return items; }
    public List<LibraryMember> getMembers() { return members; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Library name cannot be empty");
        this.name = name.trim();
    }

    public void setAddress(String address) {
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Address cannot be empty");
        this.address = address.trim();
    }

    public void addItem(LibraryItem item) {
        if (!items.contains(item)) items.add(item);
    }

    public void addMember(LibraryMember member) {
        if (!members.contains(member)) members.add(member);
    }

    // SEARCH
    public LibraryItem findItemById(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equalsIgnoreCase(id)) return item;
        }
        return null;
    }

    public List<LibraryItem> searchByTitle(String keyword) {
        String k = keyword.toLowerCase().trim();
        return items.stream()
                .filter(i -> i.getTitle().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public List<LibraryItem> searchByAuthor(String keyword) {
        String k = keyword.toLowerCase().trim();
        return items.stream()
                .filter(i -> i.getAuthor().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    // FILTER
    public List<LibraryItem> filterAvailable(boolean available) {
        return items.stream()
                .filter(i -> i.isAvailable() == available)
                .collect(Collectors.toList());
    }

    // SORT
    public List<LibraryItem> sortByTitle() {
        return items.stream()
                .sorted(Comparator.comparing(LibraryItem::getTitle, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<LibraryItem> sortByAuthor() {
        return items.stream()
                .sorted(Comparator.comparing(LibraryItem::getAuthor, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    // BORROW / RETURN (POLYMORPHISM: works with any LibraryItem)
    public boolean borrow(String itemId, int memberId) {
        LibraryItem item = findItemById(itemId);
        LibraryMember member = findMemberById(memberId);
        if (item == null || member == null) return false;
        if (!item.isAvailable()) return false;

        item.setAvailable(false);
        member.borrowItem(item);
        return true;
    }

    public boolean returnItem(String itemId, int memberId) {
        LibraryItem item = findItemById(itemId);
        LibraryMember member = findMemberById(memberId);
        if (item == null || member == null) return false;

        boolean removed = member.returnItemById(itemId);
        if (!removed) return false;

        item.setAvailable(true);
        return true;
    }

    public LibraryMember findMemberById(int id) {
        for (LibraryMember m : members) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    @Override
    public String toString() {
        return name + " | " + address + " | Items: " + items.size() + " | Members: " + members.size();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Library other)) return false;
        return name.equalsIgnoreCase(other.name) && address.equalsIgnoreCase(other.address);
    }

    @Override
    public int hashCode() {
        return (name.toLowerCase() + "|" + address.toLowerCase()).hashCode();
    }
}

