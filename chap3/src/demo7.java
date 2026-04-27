import java.util.Scanner;
public class demo7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int money = sc.nextInt();

        if (money >= 20) {
            System.out.println("余额充足，可在食堂吃一顿套餐");
        }
    }
}