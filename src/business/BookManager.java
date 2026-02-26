package business;

import model.Book;
import myInterface.IManager;

import java.util.ArrayList;
import java.util.List;

public class BookManager implements IManager<Book> {
    private List<Book> bookList = new ArrayList<>();

    @Override
    public void add(Book item) {
        bookList.add(item);
        System.out.println("Thêm sách thành công!");
    }

    @Override
    public void update(Book item) {
        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).getId() == item.getId()) {
                bookList.set(i, item);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("ID không tồn tại!");
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).getId() == id) {
                bookList.remove(i);
                System.out.println("Xóa thành công!");
                return;
            }
        }
        System.out.println("ID không tồn tại!");
    }

    @Override
    public void displayAll() {
        if (bookList.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (Book b : bookList) {
            b.displayData();
        }
    }
}
