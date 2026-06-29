package session03;
import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Yêu cầu nhập vào một số nguyên N
        System.out.print("Nhập vào một số nguyên N: ");
        int n = Integer.parseInt(scanner.nextLine());

        // 2. Xử lý số âm: Nếu N âm, chuyển thành số dương
        if (n < 0) {
            n = -n; // Hoặc có thể dùng n = Math.abs(n);
        }

        int sum = 0;

        // 3. Sử dụng vòng lặp while để tách từng chữ số
        // Vòng lặp sẽ chạy chừng nào N còn lớn hơn 0
        while (n > 0) {
            int digit = n % 10; // Lấy phần dư khi chia 10 (chính là chữ số cuối cùng)
            sum += digit;       // Cộng dồn chữ số vừa lấy vào tổng
            n /= 10;            // Chia nguyên cho 10 để loại bỏ chữ số cuối cùng vừa xử lý xong
        }

        // 4. In kết quả ra màn hình (đúng chuẩn định dạng Test Case)
        System.out.println("Tổng các chữ số là: " + sum);
    }
}
