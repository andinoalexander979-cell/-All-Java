import java.util.Scanner;
public class demo13{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalScore = 0;
        int count = 0;
        int score;
        do {
            System.out.print("请输入学生成绩（0~100，输入-1结束）：");
            score = sc.nextInt();
            if (score == -1) {
                break;
            }
            if (score >= 0 && score <= 100) {
                totalScore += score;
                count++;
            } else {
                System.out.println("成绩无效，请输入0~100之间的数字！");
            }

        } while (true);
        double avg = 0.0;
        if (count > 0) {
            avg = (double) totalScore / count;
        }
        System.out.println("======================");
        System.out.println("有效成绩人数：" + count);
        System.out.println("总分：" + totalScore);
        System.out.printf("平均分：%.2f\n", avg);

        sc.close();
    }
}