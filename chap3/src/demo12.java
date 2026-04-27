import java.util.Scanner;

public class demo12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 输入三条边
        System.out.print("请输入第一条边：");
        double a = sc.nextDouble();

        System.out.print("请输入第二条边：");
        double b = sc.nextDouble();

        System.out.print("请输入第三条边：");
        double c = sc.nextDouble();

        // 判断是否能构成三角形
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("可以构成三角形");

            // 判断类型
            if (a == b && b == c) {
                System.out.println("这是等边三角形");
            } else if (a == b || a == c || b == c) {
                System.out.println("这是等腰三角形");
            } else {
                System.out.println("这是普通三角形");
            }

        } else {
            System.out.println("不能构成三角形");
        }

        sc.close();
    }
}