import java.util.Scanner;

public class demo11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入消费金额：");
        double money = sc.nextDouble();
        double pay;

        if (money < 0) {
            System.out.println("消费金额输入错误");
        } else if (money < 10) {
            pay = money;
            System.out.println("实际支付：" + pay);
        } else if (money < 20) {
            pay = money - 2;
            System.out.println("实际支付：" + pay);
        } else if (money < 30) {
            pay = money - 5;
            System.out.println("实际支付：" + pay);
        } else {
            pay = money * 0.85;
            if (pay < 25) {
                pay = 25;
            }
            System.out.println("实际支付：" + pay);
        }

        sc.close();
    }
}