import java.util.Scanner;
public class demo1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("今天星期几");
        String xingQi = in.next();
        switch (xingQi) {
            case "星期一":
            case "星期三":
            case "星期五":
                System.out.println("学习编程");
                break;
            case "星期二":
            case "星期四":System.out.println("学习英语");
                break;
            case "星期六":
            case "星期天":
                System.out.println("休息");
                break;
            default:
                System.out.println("输入错误");

        }
    }
}
