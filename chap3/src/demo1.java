import java.util.Scanner;
public class demo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入你购买的食物的金额");
        int money = sc.nextInt();
        System.out.println(money);
        double random = Math.random();
        System.out.println(random);
        System.out.println(money*random);
    }
}
