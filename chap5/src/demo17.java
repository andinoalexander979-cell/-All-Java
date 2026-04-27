import java.util.Scanner;

public class demo17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num=0;
        System.out.println("欢迎使用MyShoopping管理系统");
        System.out.println("\n**********************************");
        System.out.println("\t\t\t\t1.客户信息管理");
        System.out.println("\t\t\t\t2.购物结算");
        System.out.println("\t\t\t\t3.真情回馈");
        System.out.println("\t\t\t\t4.注销");
        System.out.println("**********************************");
        System.out.print("请选择，输入数字：");
        num = input.nextInt();
        do {
            if (num==1){
                System.out.println("客户信息管理");
                break;
            }else if (num ==2){
                System.out.println("执行购物结算");
                break;
            }else if (num ==3){
                System.out.println("执行真情回馈");
                break;
            }else if (num==4){
                System.out.println("注销");
                break;
            }else{
                System.out.print("输入错误，请重新输入：");
                num = input.nextInt();
            }

        }while (true);
        System.out.println("\n程序结束");
    }
}
