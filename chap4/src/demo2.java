import java.util.Scanner;
public class demo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double price = 5000;
        double finalPrice = 0;

        System.out.print("请输入月份（1-12）：");
        int month = sc.nextInt();

        System.out.print("请选择舱位（1-头等舱 2-经济舱）：");
        int type = sc.nextInt();

        switch (month) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                if (type == 1) {
                    finalPrice = price * 0.9;
                } else if (type == 2) {
                    finalPrice = price * 0.8;
                }
                break;

            default:
                if (type == 1) {
                    finalPrice = price * 0.5;
                } else if (type == 2) {
                    finalPrice = price * 0.4;
                }
                break;
        }

        System.out.println("最终机票价格为：" + finalPrice + "元");
    }
}
