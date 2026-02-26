package btvn.xs2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private static List<Medicine> medicineList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========= MENU KÊ ĐƠN =========");
            System.out.println("1. Thêm thuốc vào đơn");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ (<50.000)");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    updateQuantity();
                    break;
                case 3:
                    removeMedicine();
                    break;
                case 4:
                    printInvoice();
                    break;
                case 5:
                    findCheapMedicine();
                    break;
                case 6:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 6);
    }

    public static void addMedicine() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        for (Medicine m : medicineList) {
            if (m.getDrugId().equals(id)) {
                System.out.print("Nhập số lượng thêm: ");
                int addQty = Integer.parseInt(sc.nextLine());
                m.setQuantity(m.getQuantity() + addQty);
                System.out.println("Đã cộng thêm số lượng.");
                return;
            }
        }

        System.out.print("Nhập tên thuốc: ");
        String name = sc.nextLine();

        System.out.print("Nhập đơn giá: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số lượng: ");
        int qty = Integer.parseInt(sc.nextLine());

        medicineList.add(new Medicine(id, name, price, qty));
        System.out.println("Thuốc đã được thêm.");
    }

    //  chỉnh số lượng
    public static void updateQuantity() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        Iterator<Medicine> iterator = medicineList.iterator();

        while (iterator.hasNext()) {
            Medicine m = iterator.next();
            if (m.getDrugId().equals(id)) {
                System.out.print("Nhập số lượng mới: ");
                int newQty = Integer.parseInt(sc.nextLine());

                if (newQty == 0) {
                    iterator.remove();
                    System.out.println("Thuốc đã bị xóa vì số lượng = 0.");
                } else {
                    m.setQuantity(newQty);
                    System.out.println("Đã cập nhật số lượng.");
                }
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc.");
    }

    //Xóa
    public static void removeMedicine() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();

        Iterator<Medicine> iterator = medicineList.iterator();

        while (iterator.hasNext()) {
            if (iterator.next().getDrugId().equals(id)) {
                iterator.remove();
                System.out.println("Đã xóa thuốc.");
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc.");
    }

    // in hóa đơn
    public static void printInvoice() {

        if (medicineList.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        double total = 0;

        System.out.println("\n========== HÓA ĐƠN ==========");
        System.out.printf("%-10s %-20s %-10s %-10s %-15s\n",
                "Mã", "Tên thuốc", "Giá", "SL", "Thành tiền");

        for (Medicine m : medicineList) {
            double itemTotal = m.getTotalPrice();
            total += itemTotal;

            System.out.printf("%-10s %-20s %-10.0f %-10d %-15.0f\n",
                    m.getDrugId(),
                    m.getDrugName(),
                    m.getUnitPrice(),
                    m.getQuantity(),
                    itemTotal);
        }

        System.out.println("--------------------------------------------");
        System.out.printf("TỔNG TIỀN: %.0f VNĐ\n", total);

        medicineList.clear();
        System.out.println("Đơn thuốc đã được làm mới.");
    }

    // thuốc giá rẻ
    public static void findCheapMedicine() {

        boolean found = false;

        for (Medicine m : medicineList) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m.getDrugId() + " - " + m.getDrugName()
                        + " - " + m.getUnitPrice() + " VNĐ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có thuốc giá dưới 50.000.");
        }
    }
}
