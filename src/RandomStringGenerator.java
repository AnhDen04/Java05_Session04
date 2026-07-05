import java.util.Random;
import java.util.Scanner;

public class RandomStringGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Khai báo
        String charPool = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder randomString = new StringBuilder();

        // 2. Nhập dữ liệu
        System.out.print("Nhập độ dài chuỗi ngẫu nhiên cần tạo (1 <= n <= 1000): ");
        int length = Integer.parseInt(scanner.nextLine().trim());

        // Kiểm tra
        if (length < 1 || length > 1000) {
            System.out.println("Độ dài không hợp lệ! Vui lòng nhập số trong khoảng từ 1 đến 1000.");
            return;
        }

        // 3. Xử lý dữ liệu
        for (int i = 0; i < length; i++) {
            // Lấy một chỉ số ngẫu nhiên từ 0 đến charPool.length() - 1
            int randomIndex = random.nextInt(charPool.length());

            // Lấy ký tự tại chỉ số vừa random và nối vào StringBuilder
            randomString.append(charPool.charAt(randomIndex));
        }

        // 4. In kết quả
        System.out.println("Chuỗi ngẫu nhiên được tạo ra là: " + randomString.toString());

        scanner.close();
    }
}