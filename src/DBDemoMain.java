import java.sql.SQLException;

public class DBDemoMain {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();

        try {
            System.out.println("=== READ (books) ===");
            for (String b : bookDAO.getAllBooks()) System.out.println(b);

            System.out.println("\n=== CREATE (book) ===");
            int newId = bookDAO.addBook("Algorithms", "CLRS", "ISBN999", true, 1200);
            System.out.println("Inserted book id = " + newId);

            System.out.println("\n=== UPDATE (availability) ===");
            int upd = bookDAO.updateAvailabilityByIsbn("ISBN999", false);
            System.out.println("Updated rows = " + upd);

            System.out.println("\n=== DELETE (book) ===");
            int del = bookDAO.deleteBookByIsbn("ISBN999");
            System.out.println("Deleted rows = " + del);

            System.out.println("\n=== READ (members) ===");
            for (String m : memberDAO.getAllMembers()) System.out.println(m);

            System.out.println("\n=== CREATE (member) ===");
            memberDAO.addMember(103, "Amina");
            for (String m : memberDAO.getAllMembers()) System.out.println(m);

            System.out.println("\n=== UPDATE (member name) ===");
            memberDAO.updateMemberName(103, "Amina Updated");
            for (String m : memberDAO.getAllMembers()) System.out.println(m);

            System.out.println("\n=== DELETE (member) ===");
            memberDAO.deleteMember(103);
            for (String m : memberDAO.getAllMembers()) System.out.println(m);

            System.out.println("\nDONE ✅");

        } catch (SQLException e) {
            System.out.println("DB ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
