import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) throws SQLException {

        Scanner sc = new Scanner(System.in);
        Products product = new Products();
        Customer customer = new Customer();
        Bill_Gneration bill = new Bill_Gneration();
        while ( true ) {
            System.out.println();
            System.out.println("1.Add a Product");
            System.out.println("2.Update a Product");
            System.out.println("3.Remove a Product");
            System.out.println("4.Product details");
            System.out.println("5.Add a new Customer");
            System.out.println("6.Billing");
            System.out.println("7.Searching Bill reports");
            System.out.println("0.Exit");
            System.out.println();
            System.out.print("ENTER YOUR CHOICE : ");
            int choice = sc.nextInt();
            System.out.println();

            try {
                switch (choice) {
                    case 1:
//                        System.out.print("Enter Product ID : \n");
                        int PRODUCT_ID;
                        System.out.print("Enter Product Name : \n");
                        String PRODUCT_NAME = sc.next();
                        System.out.print("Enter Product Price : \n");
                        double PRODUCT_PRICE = sc.nextDouble();
                        System.out.print("Enter Product Quantity : \n");
                        int PRODUCT_QUANTITY = sc.nextInt();
                        System.out.print("Enter Product GST : \n");
                        double PRODUCT_GST = sc.nextDouble();
                        System.out.print("Enter Product Discount : \n");
                        int PRODUCT_DIS = sc.nextInt();
                        product.Add_Product( PRODUCT_NAME, PRODUCT_PRICE, PRODUCT_QUANTITY, PRODUCT_GST, PRODUCT_DIS);
                        break;

                    case 2:
                        System.out.println();
                        System.out.println("1.Change Product_Name");
                        System.out.println("2.Change Product_Price");
                        System.out.println("3.Change Product_Quantity");
                        System.out.println("4.Change Product_GST");
                        System.out.println("5.Change Product_Discount");
                        System.out.println("6.Change Product_ID");
                        System.out.println("7.Update Product Details");
                        System.out.println("0.Exit");
                        System.out.println();
                        System.out.print("Enter your choice :");
                        choice = sc.nextInt();
                        switch (choice) {
                            case 1:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.println("Select Product : ");
                                String old_PRODUCT_NAME = sc.next();
                                System.out.print("Enter your new Product Name : \n");
                                String new_PRODUCT_NAME = sc.next();
                                product.update(old_PRODUCT_NAME, new_PRODUCT_NAME);
                                break;
                            case 2:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.println("Select Product : ");
                                PRODUCT_NAME = sc.next();
                                if(PRODUCT_NAME.matches("^[0-9]+$")) {
                                    int Product_id = Integer.parseInt(PRODUCT_NAME);
                                    System.out.print("Enter your new Price : \n");
                                    PRODUCT_PRICE = sc.nextInt();
                                    product.update(PRODUCT_PRICE,  Product_id , "price");
                                }
                                else {
                                    System.out.print("Enter your new Price : \n");
                                    PRODUCT_PRICE = sc.nextInt();
                                    product.update(PRODUCT_PRICE, PRODUCT_NAME, "price");
                                }
                                break;
                            case 3:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.println("Select Product : ");
                                PRODUCT_NAME = sc.next();
                                if(PRODUCT_NAME.matches("^[0-9]+$")) {
                                    int Product_id = Integer.parseInt(PRODUCT_NAME);
                                    System.out.print("Add Stock Quantity : \n");
                                    PRODUCT_QUANTITY = sc.nextInt();
                                    product.update(PRODUCT_QUANTITY,  Product_id , "quantity");
                                }else {
                                System.out.print("Add Stock Quantity : \n");
                                PRODUCT_QUANTITY = sc.nextInt();
                                product.update(PRODUCT_QUANTITY, PRODUCT_NAME, "quantity");}
                                break;
                            case 4:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.println("Select Product : ");
                                PRODUCT_NAME = sc.next();
                                if(PRODUCT_NAME.matches("^[0-9]+$")) {
                                    int Product_id = Integer.parseInt(PRODUCT_NAME);
                                    System.out.print("GST : \n");
                                    PRODUCT_GST= sc.nextInt();
                                    product.update(PRODUCT_GST,  Product_id , "gst");
                                }else{
                                System.out.print("GST : \n");
                                PRODUCT_GST = sc.nextDouble();
                                product.update(PRODUCT_GST, PRODUCT_NAME, "gst");}
                                break;
                            case 5:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.println("Select Product : ");
                                PRODUCT_NAME = sc.next();
                                if(PRODUCT_NAME.matches("^[0-9]+$")) {
                                    int Product_id = Integer.parseInt(PRODUCT_NAME);
                                    System.out.print("New Discount: \n");
                                    PRODUCT_DIS = sc.nextInt();
                                    product.update(PRODUCT_DIS,  Product_id , "dis");
                                }else{
                                System.out.print("New Discount : \n");
                                PRODUCT_DIS = sc.nextInt();
                                product.update(PRODUCT_DIS, PRODUCT_NAME, "dis");}
                                break;
                            case 6:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.println("Select Product : ");
                                PRODUCT_NAME = sc.next();
                                if(PRODUCT_NAME.matches("^[0-9]+$")) {
                                    int Product_id = Integer.parseInt(PRODUCT_NAME);
                                    System.out.print("Enter your New Product ID : \n");
                                    PRODUCT_ID = sc.nextInt();
                                    product.update(PRODUCT_ID,  Product_id , "id");
                                }else{
                                System.out.print("Enter your New Product ID : \n");
                                PRODUCT_ID = sc.nextInt();
                                product.update(PRODUCT_ID, PRODUCT_NAME, "id");}
                                break;
                            case 7:
                                System.out.println();
                                System.out.print("Enter Product ID : \n");
                                PRODUCT_ID = sc.nextInt();
                                System.out.print("Enter Product Name : \n");
                                PRODUCT_NAME = sc.next();
                                System.out.print("Enter Product Price : \n");
                                PRODUCT_PRICE = sc.nextDouble();
                                System.out.print("Enter Product Quantity : \n");
                                PRODUCT_QUANTITY = sc.nextInt();
                                System.out.print("Enter Product GST : \n");
                                PRODUCT_GST = sc.nextDouble();
                                System.out.print("Enter Product Discount : \n");
                                PRODUCT_DIS = sc.nextInt();
                                System.out.print("Enter Product In Date : \n");
                                String PRODUCT_IN_DATE = sc.next();
                                product.update(PRODUCT_ID, PRODUCT_NAME, PRODUCT_PRICE, PRODUCT_QUANTITY, PRODUCT_GST, PRODUCT_DIS, PRODUCT_IN_DATE);
                                break;
                            case 0:
                                System.out.println("Exiting...");
                                sc.close();
                                exit(0);
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                        break;
                    case 3:
                        System.out.println();
                        System.out.println("1.Remove by Product Name");
                        System.out.println("2.Remove by ID");
                        System.out.println();
                        System.out.print("Enter your choice :");
                        choice = sc.nextInt();
                        switch (choice) {
                            case 1:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.print("Select Product : \n");
                                PRODUCT_NAME = sc.next();
                                product.Remove_Product(PRODUCT_NAME);
                                break;
                            case 2:
                                System.out.println();
                                System.out.println("Product List");
                                product.Product_list();
                                System.out.print("Select Product : \n");
                                PRODUCT_ID = sc.nextInt();
                                product.Remove_Product(PRODUCT_ID);
                                break;
                            case 0:
                                System.out.println("Exiting...");
                                sc.close();
                                exit(0);
                                break;
                            default:
                                System.out.println();
                                System.out.println("Invalid choice.");
                        }
                        break;
                    case 4:
                        System.out.println();
                        product.Product_list();
                        break;
                    case 5:
                        System.out.println();
                        System.out.print("Enter Customer Name : ");
                        String name = sc.next();
                        System.out.println("Enter Mobile Number : ");
                        String number = sc.next();
                        customer.add(name,number);
                        break;
                    case 6:
                        System.out.println();
//                        bill.billing();
                        ArrayList<String> list1 = new ArrayList<String>();
                        ArrayList<Integer> list2 = new ArrayList<Integer>();
                        String Product_name;
                        int Product_quantity;
//                        int total_price = 0 ;
                        System.out.println("Enter QTY | Purchased Products ");
                        while(true){
                            Product_name = sc.nextLine().trim();
                            if(Product_name.isEmpty()){ break; }
                            Product_quantity = sc.nextInt();
                            list1.add(Product_name);
                            list2.add(Product_quantity);
                        }
                        bill.billingorg(list1);
//                        for (int price : list) {
//                            total_price += price;
//                        }
//                        System.out.println("Total Price = " + total_price);
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        sc.close();
                        exit(0);
                        break;

                    default:{
                        System.out.println("Invalid choice.");}
                    sc.close();
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }



    }


//    public static void clearScreen() {
//        try {
//            if (System.getProperty("os.name").contains("Windows")) {
//                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
//            } else {
//                new ProcessBuilder("clear").inheritIO().start().waitFor();
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
}