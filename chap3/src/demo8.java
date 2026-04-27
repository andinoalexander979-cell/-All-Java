import java.util.Scanner;

public class demo8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int days = sc.nextInt();

        if (days >= 4) {
            System.out.println("本周实训出勤达标，可参与实训评优！");
        } else {
            System.out.println("本周实训出勤不足，需补做实训作业");
        }
    }
}