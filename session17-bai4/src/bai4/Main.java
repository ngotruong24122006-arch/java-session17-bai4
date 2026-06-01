package bai4;

import java.sql.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        OrderManager manager =
                new OrderManager();

        int choice;

        do {

            System.out.println("\n===== SHOP MANAGEMENT =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Cập nhật khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Hiển thị đơn hàng");
            System.out.println("5. Tìm đơn theo khách hàng");
            System.out.println("0. Thoát");

            try {

                System.out.print("Chọn: ");
                choice =
                        Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Tên SP: ");
                        String name =
                                sc.nextLine();

                        System.out.print("Giá: ");
                        double price =
                                Double.parseDouble(
                                        sc.nextLine());

                        manager.addProduct(
                                new Product(name, price));
                        break;

                    case 2:

                        System.out.print("ID KH: ");
                        int customerId =
                                Integer.parseInt(
                                        sc.nextLine());

                        System.out.print("Tên mới: ");
                        String customerName =
                                sc.nextLine();

                        System.out.print("Email mới: ");
                        String email =
                                sc.nextLine();

                        manager.updateCustomer(
                                customerId,
                                new Customer(
                                        customerName,
                                        email));
                        break;

                    case 3:

                        System.out.print("ID KH: ");
                        int id =
                                Integer.parseInt(
                                        sc.nextLine());

                        System.out.print("Tổng tiền: ");
                        double total =
                                Double.parseDouble(
                                        sc.nextLine());

                        manager.createOrder(
                                new Order(
                                        id,
                                        new Date(
                                                System.currentTimeMillis()),
                                        total));
                        break;

                    case 4:
                        manager.listAllOrders();
                        break;

                    case 5:

                        System.out.print("ID KH: ");
                        int searchId =
                                Integer.parseInt(
                                        sc.nextLine());

                        manager.getOrdersByCustomer(searchId);
                        break;

                    case 0:
                        System.out.println("Thoát!");
                        break;

                    default:
                        System.out.println("Không hợp lệ!");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Sai kiểu dữ liệu!");

                choice = -1;
            }

        } while (choice != 0);

        sc.close();
    }
}
