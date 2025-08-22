/*
 Yêu cầu người dùng nhập vào một số nguyên dương N lớn hơn 1.
Viết chương trình để kiểm tra xem N có phải là số nguyên tố hay không.
 */
import java.util.Scanner;
public class bai12 {public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap mot so nguyen duong lon hon 1: ");
        int n = sc.nextInt();
        if (n <= 1) {
            System.out.println("Nhap mot so lon hon 1.");
            return;
        }
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false; // Tìm thấy ước số => không phải số nguyên tố
                break;
            }
        }
        if (isPrime) {
            System.out.println(n + " la so nguyen to.");
        } else {
            System.out.println(n + " khong phai la so nguyen to.");
        }
    }
}
