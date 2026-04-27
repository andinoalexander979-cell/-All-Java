import java.util.Scanner;
import java.util.SplittableRandom;

public class demo23 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        double balance = 1000.0;
        double quQian = 0.00;
        double shengYu = 0.00;
        String answer="n";
        do{
            System.out.print("请输入要取款的金额：");
            quQian = input.nextDouble();
            if (quQian<=0.0){
                System.out.println("取款金额必须大于0");
                continue;
            }
            if (balance<quQian){
                System.out.println("金额不足！当前余额为："+balance);
                break;
            }
            balance-=quQian;
            System.out.println("1取款成功！本次取出"+quQian+"元，"+"当前余额为："+balance);
            System.out.println("是否继续取款（y/n）");
            answer = input.next();
        }while ("y".equalsIgnoreCase(answer));
        System.out.println("交易结束，您的最终余额为："+balance);
    }
}

