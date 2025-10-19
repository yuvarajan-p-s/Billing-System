import java.sql.*;

public class Customer {
    Connection con = Database_Connection.getcon();

    public void add(String Name , String Number) throws SQLException
    {
//        if (!Number.matches("^[6-9][0-9]{9}$")) {
//            throw new IllegalArgumentException("Invalid phone number. Must be 10 digits starting with 6–9.");
//        }

        String sql ="INSERT INTO CUSTOMER_DETAILS(CUSTOMER_NAME,CUSTOMER_NUMBER) VALUES (?,?) ";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1,Name);
        stmt.setString(2,Number);
        stmt.executeUpdate();
    }
    public void Customer_list() throws SQLException {
        String sql = "SELECT CUSTOMER_NAME,CUSTOMER_NUMBER FROM CUSTOMER";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        ResultSetMetaData rm = rs.getMetaData();
        int colcount = rm.getColumnCount();
        for (int i = 1; i <= colcount; i++) {
            System.out.printf("%-20s", rm.getColumnName(i));
        }
        System.out.println();
        while (rs.next()) {
            for (int i = 1; i <= colcount; i++) {
                System.out.printf("%-20s", rs.getString(i));
            }
            System.out.println();
        }
    }

}
