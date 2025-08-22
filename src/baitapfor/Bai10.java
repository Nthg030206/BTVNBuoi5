/*
-Dòng 1 (i=1):
In 2 dấu cách (vì h - i = 3 - 1 = 2)
In 1 dấu sao
Kết quả: " *"
-Dòng 2 (i=2):
In 1 dấu cách
In dấu sao
In 1 dấu cách (vì 2*i - 3 = 4 - 3 = 1)
In dấu sao
Kết quả: " * *"
-Dòng 3 (i=3):
In 0 dấu cách
In 5 dấu sao (2*h - 1 = 5)
Kết quả: "*****"
  */
import java.util.Scanner;
public class Bai10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = 3;
        for (int i = 1; i <= h; i++) {
            for (int j = 1; j <= h - i; j++) {
                System.out.print(" ");
            }
            if (i == 1) {
                System.out.println("*");
            } else if (i == h) {
                for (int sao = 1; sao <= 2 * h - 1; sao++) {
                    System.out.print("*");
                }
                System.out.println();
            } else {
                System.out.print("*");
                for (int sao = 1; sao <= 2 * i - 3; sao++) {
                    System.out.print(" ");
                }
                System.out.println("*");
            }
        }
    }
}
