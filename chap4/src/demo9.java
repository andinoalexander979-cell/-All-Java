import java.util.Scanner;

public class demo9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("是否会员（是/否）：");
        String vip = sc.next();
        System.out.print("购买杯数：");
        int count = sc.nextInt();

        double price = 15.0;
        double total = 0;

        if (vip.equals("是")) {
            if (count == 1) {
                total = price * count * 0.9;
            } else if (count == 2) {
                total = price * count * 0.8;
            } else if (count >= 3) {
                total = price * count * 0.7;
            }
        } else {
            if (count == 1) {
                total = price * count;
            } else if (count == 2) {
                total = price * count * 0.9;
            } else if (count >= 3) {
                total = price * count * 0.8;
            }
        }

        System.out.println("实际应付：" + total + "元");
    }
}