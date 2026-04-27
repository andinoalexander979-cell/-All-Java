import java.util.Scanner;
public class demo9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if (score >= 90) {
            System.out.println("一等奖，可晋级省级比赛！");
        } else if (score >= 80) {
            System.out.println("二等奖，颁发校级证书");
        } else if (score >= 70) {
            System.out.println("三等奖，奖励实训耗材一套");
        } else if (score >= 60) {
            System.out.println("优秀奖，鼓励奖证书");
        } else {
            System.out.println("未获奖，继续练习备战下次比赛");
        }
    }
}