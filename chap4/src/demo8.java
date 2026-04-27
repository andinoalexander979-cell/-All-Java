import java.util.Scanner;

public class demo8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入年级：");
        String grade = sc.next();
        System.out.print("请输入方向：");
        String direction = sc.next();

        if (grade.equals("大一")) {
            System.out.println("录取");
        } else if (grade.equals("大二")) {
            if (direction.equals("编程")) {
                System.out.println("录取");
            } else {
                System.out.println("不录取");
            }
        } else if (grade.equals("大三")) {
            if (direction.equals("设计")) {
                System.out.println("录取");
            } else {
                System.out.println("不录取");
            }
        } else if (grade.equals("大四")) {
            if (direction.equals("运营")) {
                System.out.println("录取");
            } else {
                System.out.println("不录取");
            }
        } else {
            System.out.println("不录取");
        }
    }
}