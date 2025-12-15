public class LibraryMember {
    private String name;
    private int id;
    private int borrowed = 0;

    public LibraryMember(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getBorrowed() { return borrowed; }

    public void borrowBook() { borrowed++; }

    public void returnBook() {
        if (borrowed > 0) borrowed--;
    }

    public void printInfo() {
        System.out.println(name + " | ID: " + id +
                " | Borrowed: " + borrowed);
    }
}
