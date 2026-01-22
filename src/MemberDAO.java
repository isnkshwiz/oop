import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public int addMember(int id, String name) throws SQLException {
        String sql = "INSERT INTO library_member(id, name) VALUES (?, ?)";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            return ps.executeUpdate();
        }
    }

    public List<String> getAllMembers() throws SQLException {
        String sql = "SELECT id, name FROM library_member ORDER BY id";
        List<String> result = new ArrayList<>();

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(rs.getInt("id") + " | " + rs.getString("name"));
            }
        }
        return result;
    }

    public int updateMemberName(int id, String newName) throws SQLException {
        String sql = "UPDATE library_member SET name = ? WHERE id = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newName);
            ps.setInt(2, id);
            return ps.executeUpdate();
        }
    }

    public int deleteMember(int id) throws SQLException {
        String sql = "DELETE FROM library_member WHERE id = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
}
