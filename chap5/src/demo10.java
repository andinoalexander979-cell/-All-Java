import java.util.Scanner;
public class demo10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        int max = 0;
        int min = 100;
        int score;

        System.out.println("===== 学生成绩分析 =====");
        System.out.println("请输入0~100的成绩，输入-1结束输入：");
        while (true) {
            System.out.print("请输入成绩：");
            score = scanner.nextInt();
            if (score == -1) {
                break;
            }
            if (score < 0 || score > 100) {
                System.out.println("成绩无效，请输入0~100之间的整数！");
                continue;
            }
            sum += score;
            count++;
            if (score > max) {
                max = score;
            }
            if (score < min) {
                min = score;
            }
        }
        System.out.println("======================");
        if (count == 0) {
            System.out.println("未输入任何成绩");
        } else {
            double avg = (double) sum / count;
            System.out.println("总成绩：" + sum);
            System.out.println("总人数：" + count);
            System.out.println("最高分：" + max);
            System.out.println("最低分：" + min);
            System.out.printf("平均分：%.2f\n", avg);
        }

        scanner.close();
    }
}