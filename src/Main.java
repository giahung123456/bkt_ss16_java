import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProductRepository repo = new ProductRepository();
        repo.add(new ElectronicProduct("E01", "Laptop", 15000000, 24));
        repo.add(new ElectronicProduct("E02", "Smartphone", 10000000, 12));
        repo.add(new FoodProduct("F01", "Milk", 50000, 10));
        repo.add(new FoodProduct("F02", "Bread", 20000, 5));
        System.out.println("=== Danh sách sản phẩm ===");
        for (Product p : repo.findAll()) {
            p.displayInfo();
            System.out.println("Thành tiền: " + p.calculateFinalPrice());
            System.out.println("-------------------------");
        }
        System.out.println("=== Tìm sản phẩm theo ID ===");
        Product found = repo.findById("E01");
        if (found != null) {
            found.displayInfo();
            System.out.println("Thành tiền: " + found.calculateFinalPrice());
        } else {
            System.out.println("Không tìm thấy sản phẩm!");
        }
        System.out.println("=== Sắp xếp theo giá tăng dần ===");
        List<Product> sorted = repo.findAll();
        Collections.sort(sorted, Comparator.comparingDouble(Product::calculateFinalPrice));
        for (Product p : sorted) {
            p.displayInfo();
            System.out.println("Thành tiền: " + p.calculateFinalPrice());
        }
        System.out.println("=== Thống kê số lượng theo loại ===");
        Map<String, Integer> stats = new HashMap<>();
        for (Product p : repo.findAll()) {
            String type = (p instanceof ElectronicProduct) ? "Electronic" : "Food";
            stats.put(type, stats.getOrDefault(type, 0) + 1);
        }
        System.out.println(stats);
    }
}
