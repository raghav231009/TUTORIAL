
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class Rule {
    private int id;
    private String keyword;

    public Rule(int id, String keyword) {
        this.id = id;
        this.keyword = keyword;
    }

    public int getId() {
        return id;
    }

    public String getKeyword() {
        return keyword;
    }

    @Override
    public String toString() {
        return "Rule{id=" + id + ", keyword='" + keyword + "'}";
    }
}

public class CyberBullyJDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/cyberbullydb";
    private static final String USER = "root";       // your MySQL username
    private static final String PASSWORD = "root";   // your MySQL password

    // Method to get connection
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // READ all rules
    private static List<Rule> getAllRules() {
        List<Rule> rules = new ArrayList<>();
        String query = "SELECT * FROM rules";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                rules.add(new Rule(rs.getInt("id"), rs.getString("keyword")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rules;
    }

    // UPDATE rule keyword
    private static boolean updateRule(int id, String newKeyword) {
        String query = "UPDATE rules SET keyword = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newKeyword);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE a rule
    private static boolean deleteRule(int id) {
        String query = "DELETE FROM rules WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== All Rules (Before Update/Delete) ===");
        List<Rule> rules = getAllRules();
        for (Rule r : rules) {
            System.out.println(r);
        }

        System.out.println("\nUpdating rule with ID = 1...");
        if (updateRule(1, "fool")) {
            System.out.println("Rule updated successfully!");
        }

        System.out.println("\nDeleting rule with ID = 2...");
        if (deleteRule(2)) {
            System.out.println("Rule deleted successfully!");
        }

        System.out.println("\n=== All Rules (After Update/Delete) ===");
        List<Rule> updatedRules = getAllRules();
        for (Rule r : updatedRules) {
            System.out.println(r);
        }
    }
}

