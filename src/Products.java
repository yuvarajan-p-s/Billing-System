import java.sql.Connection;
import java.sql.*;

public class Products {

    public Connection con = Database_Connection.getcon();

    public void Add_Product(String PRODUCT_NAME, double PRODUCT_PRICE,int PRODUCT_QUANTITY,
                            double PRODUCT_GST, int PRODUCT_DIS) throws SQLException
    {
      String sql = "INSERT INTO PRODUCTS (PRODUCT_NAME,PRODUCT_PRICE,PRODUCT_QUANTITY,PRODUCT_GST,PRODUCT_DIS,PRODUCT_IN_DATE) VALUES(?,?,?,?,?,NOW())";
      PreparedStatement stmt = con.prepareStatement(sql);
//      stmt.setInt(1, PRODUCT_ID);
      stmt.setString(1,PRODUCT_NAME);
      stmt.setDouble(2,PRODUCT_PRICE);
      stmt.setInt(3,PRODUCT_QUANTITY);
      stmt.setDouble(4,PRODUCT_GST);
      stmt.setInt(5,PRODUCT_DIS);
      stmt.executeUpdate();
    }


    public void Product_list() throws SQLException{
        String sql = "SELECT PRODUCT_ID,PRODUCT_NAME,PRODUCT_PRICE, PRODUCT_QUANTITY, PRODUCT_GST, PRODUCT_DIS,PRODUCT_IN_DATE FROM PRODUCTS ";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        ResultSetMetaData rm = rs.getMetaData();
        int colcount = rm.getColumnCount();
        for (int i = 1; i <= colcount; i++) {
            System.out.printf("%-20s",rm.getColumnName(i));
        }
        System.out.println();
        while(rs.next()){
            for (int i = 1; i <= colcount ; i++) {
                System.out.printf("%-20s",rs.getString(i));
            }
        System.out.println();
        }
    }
    public void update(String old_Product_Name,String new_Product_name) throws SQLException {
        String sql = "UPDATE PRODUCTS SET PRODUCT_NAME = ? WHERE PRODUCT_NAME = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(2,old_Product_Name);
        stmt.setString(1,new_Product_name);
        stmt.executeUpdate();
    }
    public void update(double price_or_gst_or_dis_or_quan,String PRODUCT_NAME, String str) throws SQLException {

        if(str.equals("price")) {
            String sql = "UPDATE PRODUCTS SET PRODUCT_PRICE = ? WHERE PRODUCT_NAME = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setString(2,PRODUCT_NAME);
            stmt.executeUpdate();
        }

        if(str.equals("gst")) {
            String sql = "UPDATE PRODUCTS SET PRODUCT_GST = ? WHERE PRODUCT_NAME = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setString(2,PRODUCT_NAME);
            stmt.executeUpdate();
        }

        if(str.equals("dis")) {
            String sql = "UPDATE PRODUCTS SET PRODUCT_DIS = ? WHERE PRODUCT_NAME = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setString(2,PRODUCT_NAME);
            stmt.executeUpdate();
        }
        if(str.equals("quantity")){
            String sql = "UPDATE PRODUCTS SET PRODUCT_QUANTITY = PRODUCT_QUANTITY + ? WHERE PRODUCT_NAME = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setString(2,PRODUCT_NAME);
            stmt.executeUpdate();
        }
    }
    public void update(double price_or_gst_or_dis_or_quan,int PRODUCT_ID, String str) throws SQLException {

        if(str.equals("price")) {
            String sql = "UPDATE PRODUCTS SET PRODUCT_PRICE = ? WHERE PRODUCT_ID = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setInt(2,PRODUCT_ID);
            stmt.executeUpdate();
        }

        if(str.equals("gst")) {
            String sql = "UPDATE PRODUCTS SET PRODUCT_GST = ? WHERE PRODUCT_ID = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setInt(2,PRODUCT_ID);
            stmt.executeUpdate();
        }

        if(str.equals("dis")) {
            String sql = "UPDATE PRODUCTS SET PRODUCT_DIS = ? WHERE PRODUCT_ID = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setInt(2,PRODUCT_ID);
            stmt.executeUpdate();
        }
        if(str.equals("quantity")){
            String sql = "UPDATE PRODUCTS SET PRODUCT_QUANTITY = PRODUCT_QUANTITY + ? WHERE PRODUCT_ID = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDouble(1,price_or_gst_or_dis_or_quan);
            stmt.setInt(2,PRODUCT_ID);
            stmt.executeUpdate();
        }
    }
    public void update(int PRODUCT_ID, String PRODUCT_NAME, double PRODUCT_PRICE,int PRODUCT_QUANTITY,
                       double PRODUCT_GST, int PRODUCT_DIS ,String PRODUCT_IN_DATE) throws SQLException
    {
        String sql = "UPDATE PRODUCTS SET PRODUCT_ID=?,PRODUCT_NAME=?,PRODUCT_PRICE=?,PRODUCT_QUANTITY=?,PRODUCT_GST=?,PRODUCT_DIS=?,PRODUCT_IN_DATE=? WHERE PRODUCT_NAME = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, PRODUCT_ID);
        stmt.setString(2,PRODUCT_NAME);
        stmt.setDouble(3,PRODUCT_PRICE);
        stmt.setInt(4,PRODUCT_QUANTITY);
        stmt.setDouble(5,PRODUCT_GST);
        stmt.setInt(6,PRODUCT_DIS);
        stmt.setDate(7,Date.valueOf(PRODUCT_IN_DATE) );
        stmt.executeUpdate();

    }
    public int price(String PRODUCT_NAME) throws SQLException{
        String sql = "SELECT PRODUCT_PRICE FROM PRODUCTS WHERE PRODUCT_NAME = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1,PRODUCT_NAME);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {   // move to first row
            return rs.getInt("PRODUCT_PRICE"); // or rs.getInt(1)
        } else {
            return 0; // product not found
        }

    }
    public void deletecol() throws SQLException {
        String sql = " ALTER TABLE PRODUCTS DROP COLUMN PRODUCT_QUANTITY";
        Statement stmt = con.createStatement();
        stmt.executeUpdate(sql);
    }
    public void Remove_Product(int PRODUCT_ID) throws SQLException{
        String sql = "DROP FROM products WHERE PRODUCT_ID = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1,PRODUCT_ID);
        stmt.executeUpdate();
    }
    public void Remove_Product(String PRODUCT_NAME) throws SQLException{
        String sql = "DROP FROM products WHERE PRODUCT_NAME = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1,PRODUCT_NAME);
        stmt.executeUpdate();
    }



}
