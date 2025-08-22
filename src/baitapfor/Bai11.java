 /* Viết một chương trình mô phỏng việc tung hai con xúc xắc 6 mặt. 
Chương trình sẽ tiếp tục tung xúc xắc cho đến khi cả hai con xúc xắc ra cùng một giá trị (ví dụ: 1-1, 2-2, 6-6).
Đếm và in ra số lần tung cần thiết để đạt được kết quả này.
Gợi ý: Sử dụng vòng lặp while hoặc do-while. Trong mỗi vòng lặp, tạo ra hai số ngẫu nhiên từ 1 đến 6. 
Vòng lặp sẽ tiếp tục chừng nào hai số này còn khác nhau.
Ví dụ:
Lần tung 1: 2 và 5
Lần tung 2: 6 và 1
Lần tung 3: 4 và 4
Bạn đã tung ra hai số giống nhau sau 3 lần thử!
*/

import java.util.Scanner;
import java.util.Random;
public class Bai11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int dem = 0;
        int xx1, xx2;
        do {
            xx1 = rand.nextInt(6) + 1; // Tạo số từ 1 đến 6
            xx2 = rand.nextInt(6) + 1;
            dem++;
            System.out.println("Lan tung " + dem + ": " + xx1 + " va " + xx2);
        } while (xx1 != xx2); // Lặp lại nếu hai xúc xắc chưa giống nhau
        System.out.println("Ban da tung ra hai so giong nhau sau " + dem + " lan thu!");
    }
}
      