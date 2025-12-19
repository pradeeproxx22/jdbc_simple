import java.sql.*;

class Main {

  public static void main(String[] args) {
    // 1.Database URL
    String url = "jdbc:postgresql://localhost:5432/dbdemo";
    // 2.Database username & password
    String user = "postgres";
    String password = "@Pra22deep";

    try {

      // 3.Driver load
      Class.forName("org.postgresql.Driver");
      System.out.println("Drive loaded Successfully");

      // 4. Connection create
      Connection con = DriverManager.getConnection(url, user, password);
      System.out.println("Connection Created Successfully");

      // 5. SQL execute
      Statement stmt = con.createStatement();
      ResultSet rs = stmt.executeQuery("SELECT * FROM studentss");

      // 6. Data read

      while (rs.next()) {
        System.out.println(
            rs.getInt("id") + " " +
                rs.getString("name") + " " +
                rs.getInt("marks"));

      }

      // 7 Close connection
      con.close();

    }

    catch (Exception e) {
      System.out.println(" Error: " + e);
    }
  }
}
