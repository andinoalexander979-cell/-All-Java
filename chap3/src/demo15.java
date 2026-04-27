import java.util.Scanner;

public class demo15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入学生成绩（0~100）：");
        int score = sc.nextInt();

        if (score >= 0 && score <= 100) {

            if (score >= 90) {
                score += 5;
            } else if (score >= 60) {
                score += 3;
            } else {
                score += 10;
            }
            if (score > 100) {
                score = 100;
            }

            System.out.println("加分后的成绩为：" + score);

        } else {
            System.out.println("输入错误");
        }

        sc.close();
    }
}