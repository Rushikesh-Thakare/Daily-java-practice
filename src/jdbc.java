import java.sql.*;

public class jdbc {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");
            String url = "jdbc:postgresql://localhost:5432/Test";
            String uName = "postgres";
            String pass = "Rushi@143";
            String sql = "select fullname from boys where id=1 ";

            Connection con = DriverManager.getConnection(url, uName, pass);
            System.out.println("connected");

            Statement st = con.createStatement();
            ResultSet rs= st.executeQuery(sql);
            rs.next();

            String result = rs.getString("fullname");

            System.out.println("data from DB: "+result);


        }
        catch (Exception e) {
            System.out.println("exception caught "+e);
        }


    }
}