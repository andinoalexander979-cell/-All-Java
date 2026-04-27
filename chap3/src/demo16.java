import java.util.Scanner;
public class demo16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入您的年龄：");
        int age = sc.nextInt();
        System.out.print("请输入您的身高（米）：");
        double  height = sc.nextDouble();
        if (age < 12 && height < 1.5) {
            System.out.println("您可以购买儿童票，50元");
        } else if (age >=12 && age < 60) {
            System.out.println("您可以购买成票，100元");
        }else {
            System.out.println("您可以购买老年票，80元");
        }
    }
}

