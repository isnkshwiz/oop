import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public int addBook(String title, String author, String isbn, boolean available, int pages) throws SQLException {
        String sql = "INSERT INTO book(title, author, isbn, available, pages) VALUES (?, ?, ?, ?, ?) RETURNING id";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, isbn);
            ps.setBoolean(4, available);
            ps.setInt(5, pages);

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt("id");
            }
        }
    }

    public List<String> getAllBooks() throws SQLException {
        String sql = "SELECT id, title, author, isbn, available, pages FROM book ORDER BY id";
        List<String> result = new ArrayList<>();

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getString("isbn") + " | available=" +
                                rs.getBoolean("available") + " | pages=" +
                                rs.getInt("pages")
                );
            }
        }
        return result;
    }

    public int updateAvailabilityByIsbn(String isbn, boolean available) throws SQLException {
        String sql = "UPDATE book SET available = ? WHERE isbn = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, available);
            ps.setString(2, isbn);
            return ps.executeUpdate(); // returns how many rows changed
        }
    }

    public int deleteBookByIsbn(String isbn) throws SQLException {
        String sql = "DELETE FROM book WHERE isbn = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, isbn);
            return ps.executeUpdate();
        }
    }
}
