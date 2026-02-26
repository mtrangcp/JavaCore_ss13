import business.BookManager;
import business.CategoryManager;
import model.Book;
import model.Category;
import myInterface.IManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        IManager<Category> categoryManager = new CategoryManager();
        IManager<Book> bookManager = new BookManager();

        int choice;

        do {
            System.out.println("\n===== MENU CHÍNH =====");
            System.out.println("1. Quản lý Danh mục");
            System.out.println("2. Quản lý Sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    int catChoice;
                    do {
                        System.out.println("\n--- QUẢN LÝ DANH MỤC ---");
                        System.out.println("1. Thêm");
                        System.out.println("2. Sửa");
                        System.out.println("3. Xóa");
                        System.out.println("4. Hiển thị");
                        System.out.println("0. Quay lại");
                        System.out.print("Chọn: ");
                        catChoice = Integer.parseInt(scanner.nextLine());

                        switch (catChoice) {
                            case 1:
                                System.out.print("Nhập ID: ");
                                int id = Integer.parseInt(scanner.nextLine());
                                System.out.print("Nhập tên: ");
                                String name = scanner.nextLine();
                                System.out.print("Nhập mô tả: ");
                                String des = scanner.nextLine();
                                categoryManager.add(new Category(id, name, des));
                                break;

                            case 2:
                                System.out.print("Nhập ID cần sửa: ");
                                int upId = Integer.parseInt(scanner.nextLine());
                                System.out.print("Nhập tên mới: ");
                                String upName = scanner.nextLine();
                                System.out.print("Nhập mô tả mới: ");
                                String upDes = scanner.nextLine();
                                categoryManager.update(new Category(upId, upName, upDes));
                                break;

                            case 3:
                                System.out.print("Nhập ID cần xóa: ");
                                int delId = Integer.parseInt(scanner.nextLine());
                                categoryManager.delete(delId);
                                break;

                            case 4:
                                categoryManager.displayAll();
                                break;

                            case 0:
                                System.out.println("Quay lại!");

                            default:
                                System.out.println("Lựa chọn không hợp lệ!");
                        }
                    } while (catChoice != 0);
                    break;

                case 2:
                    int bookChoice;
                    do {
                        System.out.println("\n--- QUẢN LÝ SÁCH ---");
                        System.out.println("1. Thêm");
                        System.out.println("2. Sửa");
                        System.out.println("3. Xóa");
                        System.out.println("4. Hiển thị");
                        System.out.println("0. Quay lại");
                        System.out.print("Chọn: ");
                        bookChoice = Integer.parseInt(scanner.nextLine());

                        switch (bookChoice) {
                            case 1:
                                System.out.print("Nhập ID sách: ");
                                int id = Integer.parseInt(scanner.nextLine());
                                System.out.print("Nhập tiêu đề: ");
                                String title = scanner.nextLine();
                                System.out.print("Nhập tác giả: ");
                                String author = scanner.nextLine();

                                System.out.println("Danh sách danh mục:");
                                categoryManager.displayAll();

                                System.out.print("Nhập categoryId: ");
                                int catId = Integer.parseInt(scanner.nextLine());

                                bookManager.add(new Book(id, title, author, catId));
                                break;

                            case 2:
                                System.out.print("Nhập ID cần sửa: ");
                                int upId = Integer.parseInt(scanner.nextLine());
                                System.out.print("Nhập tiêu đề mới: ");
                                String upTitle = scanner.nextLine();
                                System.out.print("Nhập tác giả mới: ");
                                String upAuthor = scanner.nextLine();
                                System.out.print("Nhập categoryId mới: ");
                                int upCatId = Integer.parseInt(scanner.nextLine());

                                bookManager.update(new Book(upId, upTitle, upAuthor, upCatId));
                                break;

                            case 3:
                                System.out.print("Nhập ID cần xóa: ");
                                int delId = Integer.parseInt(scanner.nextLine());
                                bookManager.delete(delId);
                                break;

                            case 4:
                                bookManager.displayAll();
                                break;

                            case 0:
                                System.out.println("Quay lại!");

                            default:
                                System.out.println("Lựa chọn không hợp lệ!");
                        }
                    } while (bookChoice != 0);
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);

    }
}