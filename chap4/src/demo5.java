import java.util.Scanner;
public class demo5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1、登录系统");
        System.out.println("2、退出");
        System.out.println("请输入数字");
        int num = input.nextInt();
        switch (num) {
            case 1:
                System.out.println("1.客户信息管理");
                System.out.println("2.购物结算");
                System.out.println("3.真情回顾");
                System.out.println("4.注销");
                break;
            case 2:
                System.out.println("再见");
                break;
            default:
                System.out.println("输入错误");
        }
    }
}