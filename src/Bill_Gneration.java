import com.mysql.cj.protocol.a.ResultsetRowReader;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bill_Gneration {
    Products product = new Products();
    Scanner sc = new Scanner(System.in);
    Connection con = Database_Connection.getcon();

    public void billing() throws SQLException
    {
        ArrayList<Integer> listofprice = new ArrayList<Integer>();
        ArrayList<String> listofproducts = new ArrayList<String>();
        String Product_name = null ;
        int total_price = 0 ;
        sc.nextLine();
        System.out.print("Enter Purchased Products : ");
        while(true){
            Product_name = sc.nextLine().trim();
            if(Product_name.isEmpty()){ break; }
            listofprice.add(product.price(Product_name));
        }
        for (int price : listofprice) {
            total_price += price;
        }
        System.out.println("Total Price = " + total_price);
    }
    public void billingorg(ArrayList<String> product_names) throws SQLException{
        String sql1 = "SELECT PRODUCT_NAME,PRODUCT_PRICE,PRODUCT_GST,PRODUCT_DIS FROM PRODUCTS WHERE  PRODUCT_NAME = ?";
        PreparedStatement stmt1 = con.prepareStatement(sql1);
        String sql2 = "UPDATE PRODUCTS SET PRODUCT_QUANTITY = PRODUCT_QUANTITY - 1  WHERE PRODUCT_NAME = ?";
        PreparedStatement stmt2 = con.prepareStatement(sql2);
        int total = 0;
        int i = 0;
        System.out.println("PURCHASED ITEMS");
        System.out.println();
        while( i < product_names.size() ){
            stmt1.setString(1,product_names.get(i));
            ResultSet rs =  stmt1.executeQuery();
            stmt2.setString(1,product_names.get(i));
            stmt2.executeUpdate();
            while(rs.next()){
            String Product_name = rs.getString("PRODUCT_NAME");
            int Product_Price = rs.getInt("PRODUCT_PRICE");
            double GST = rs.getDouble("PRODUCT_GST");
            total+=Product_Price;
            System.out.printf("%-20s",Product_name);
            System.out.printf("%-20s",Product_Price);
            System.out.printf("%-20s",GST);
            System.out.println();
            i++;
            }
        }
        System.out.println();
        System.out.printf("Total : %-20d",total);
        System.out.println();
        sc.close();
    }
}
