package business;

import model.Category;
import myInterface.IManager;

import java.util.ArrayList;
import java.util.List;

public class CategoryManager implements IManager<Category> {
    private List<Category> categoryList = new ArrayList<>();

    @Override
    public void add(Category item) {
        categoryList.add(item);
        System.out.println("Thêm danh mục thành công!");
    }

    @Override
    public void update(Category item) {
        for (int i = 0; i< categoryList.size(); i++) {
            if (categoryList.get(i).getId() == item.getId()) {
                categoryList.set(i, item);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("ID không tồn tại!");
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < categoryList.size(); i++) {
            if (categoryList.get(i).getId() == id) {
                categoryList.remove(i);
                System.out.println("Xóa thành công!");
                return;
            }
        }
        System.out.println("ID không tồn tại!");
    }

    @Override
    public void displayAll() {
        if (categoryList.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (Category c : categoryList) {
            c.displayData();
        }
    }
}
