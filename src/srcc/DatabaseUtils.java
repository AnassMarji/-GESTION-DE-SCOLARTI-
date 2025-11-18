package srcc;

//DatabaseUtils.java
import java.sql.*;

public class DatabaseUtils {
 private static final String URL = "jdbc:mysql://192.168.1.33:3306/scolarite";
 private static final String USER = "adminDB";
 private static final String PASSWORD = "admin123@Com";

 // 1) connect
 public static Connection connect() {
     try {
         // Ensure MySQL driver is loaded (for older Java versions)
         Class.forName("com.mysql.cj.jdbc.Driver");
         Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
         return con;
     } catch (ClassNotFoundException e) {
         System.err.println("Driver JDBC non trouvé : " + e.getMessage());
         return null;
     } catch (SQLException e) {
         System.err.println("Erreur de connexion : " + e.getMessage());
         return null;
     }
 }

 // 2) getEmailByCne
 public static String getEmailByCne(String cne, Connection con) {
     if (con == null) return null;
     String sql = "SELECT email FROM etudiant WHERE cne = ?";
     try (PreparedStatement pst = con.prepareStatement(sql)) {
         pst.setString(1, cne);
         try (ResultSet rs = pst.executeQuery()) {
             if (rs.next()) {
                 return rs.getString("email");
             } else {
                 return null;
             }
         }
     } catch (SQLException e) {
         System.err.println("getEmailByCne - Erreur SQL: " + e.getMessage());
         return null;
     }
 }

 // 3) getTelByCne
 public static String getTelByCne(String cne, Connection con) {
     if (con == null) return null;
     String sql = "SELECT Tel FROM etudiant WHERE cne = ?";
     try (PreparedStatement pst = con.prepareStatement(sql)) {
         pst.setString(1, cne);
         try (ResultSet rs = pst.executeQuery()) {
             if (rs.next()) {
                 return rs.getString("Tel");
             } else {
                 return null;
             }
         }
     } catch (SQLException e) {
         System.err.println("getTelByCne - Erreur SQL: " + e.getMessage());
         return null;
     }
 }

 // 4) getResult (moyenne)
 public static String getResult(String cne, Connection con) {
     if (con == null) return null;
     String sql = "SELECT MoyGenerale FROM etudiant WHERE cne = ?";
     try (PreparedStatement pst = con.prepareStatement(sql)) {
         pst.setString(1, cne);
         try (ResultSet rs = pst.executeQuery()) {
             if (rs.next()) {
                 float moy = rs.getFloat("MoyGenerale");
                 return Float.toString(moy);
             } else {
                 return null;
             }
         }
     } catch (SQLException e) {
         System.err.println("getResult - Erreur SQL: " + e.getMessage());
         return null;
     }
 }

 // 5) updateEmail
 public static boolean updateEmail(String cne, String newEmail, Connection con) {
     if (con == null) return false;
     String sql = "UPDATE etudiant SET email = ? WHERE cne = ?";
     try (PreparedStatement pst = con.prepareStatement(sql)) {
         pst.setString(1, newEmail);
         pst.setString(2, cne);
         int affected = pst.executeUpdate();
         return affected > 0;
     } catch (SQLException e) {
         System.err.println("updateEmail - Erreur SQL: " + e.getMessage());
         return false;
     }
 }

 // 6) insertStudent
 public static boolean insertStudent(String cne, String tel, String email, float moyGenerale, Connection con) {
     if (con == null) return false;
     String sql = "INSERT INTO etudiant (cne, Tel, email, MoyGenerale) VALUES (?, ?, ?, ?)";
     try (PreparedStatement pst = con.prepareStatement(sql)) {
         pst.setString(1, cne);
         pst.setString(2, tel);
         pst.setString(3, email);
         pst.setFloat(4, moyGenerale);
         int affected = pst.executeUpdate();
         return affected > 0;
     } catch (SQLException e) {
         System.err.println("insertStudent - Erreur SQL: " + e.getMessage());
         return false;
     }
 }

 // 7) deleteStudent
 public static boolean deleteStudent(String cne, Connection con) {
     if (con == null) return false;
     String sql = "DELETE FROM etudiant WHERE cne = ?";
     try (PreparedStatement pst = con.prepareStatement(sql)) {
         pst.setString(1, cne);
         int affected = pst.executeUpdate();
         return affected > 0;
     } catch (SQLException e) {
         System.err.println("deleteStudent - Erreur SQL: " + e.getMessage());
         return false;
     }
 }

 // 8) getAllStudents (retrieve and display)
 public static void getAllStudents(Connection con) {
     if (con == null) {
         System.err.println("Connexion nulle.");
         return;
     }
     String sql = "SELECT cne, Tel, email, MoyGenerale FROM etudiant";
     try (Statement st = con.createStatement();
          ResultSet rs = st.executeQuery(sql)) {
         while (rs.next()) {
             String cne = rs.getString("cne");
             String tel = rs.getString("Tel");
             String email = rs.getString("email");
             float moy = rs.getFloat("MoyGenerale");
             System.out.println("CNE: " + cne + " | Tel: " + tel + " | Email: " + email + " | Moy: " + moy);
         }
     } catch (SQLException e) {
         System.err.println("getAllStudents - Erreur SQL: " + e.getMessage());
     }
 }

 // 9) studentExists
 public static boolean studentExists(String cne, Connection con) {
     if (con == null) return false;
     String sql = "SELECT 1 FROM etudiant WHERE cne = ? LIMIT 1";
     try (PreparedStatement pst = con.prepareStatement(sql)) {
         pst.setString(1, cne);
         try (ResultSet rs = pst.executeQuery()) {
             return rs.next();
         }
     } catch (SQLException e) {
         System.err.println("studentExists - Erreur SQL: " + e.getMessage());
         return false;
     }
 }
}
