import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class demo6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入你的购买物品的金额：");
        int money = input.nextInt();
        if (money < 50) {
            System.out.println("本次消费金额为：" + money);
        } else if (money < 100 && money >= 50) {
            System.out.println("1、满50元，加2元换购百世可乐一瓶");
            System.out.println("2、不换购");
            System.out.println("请输入数字");
            if (input.hasNextInt()) {
                int num = input.nextInt();
                switch (num) {
                    case 1:
                        System.out.println("您本次的消费金额为：" + (money + 2));
                        System.out.println("成功换购：百世可乐一瓶");
                        break;
                    case 2:
                        System.out.println("您本次的消费金额为：" + money);
                        break;
                }
            } else {
                System.err.println("请输入正确的数字");

            }
        } else if (money < 200 && money >= 100) {
            System.out.println("1、满100元，加3元换购500ml可乐一瓶");
            System.out.println("2、满100元，加10元换购5公斤面粉");
            System.out.println("3、不换购");
            System.out.println("请输入数字：");
            if (input.hasNextInt()) {
                int num = input.nextInt();
                switch (num) {
                    case 1:
                        System.out.println("您本次的消费金额为：" + (money + 3));
                        System.out.println("成功换购：500ml可乐一瓶");
                        break;
                    case 2:
                        System.out.println("您本次的消费金额为：" + (money + 10));
                        System.out.println("成功换购：5公斤面粉");
                        break;
                    case 3:
                        System.out.println("您本次的消费金额为：" + money);
                        break;
                }
            } else {
                System.err.println("请输入正确的数字");
            }
        }else if (money  > 199) {
            System.out.println("1、满200元，加10元换购1个苏泊尔炒菜锅");
            System.out.println("2、满100元，加10元换购欧莱雅爽肤水一瓶");
            System.out.println("3、不换购");
            System.out.println("请输入数字：");
            if (input.hasNextInt()) {
                int num = input.nextInt();
                switch (num) {
                    case 1:
                        System.out.println("您本次的消费金额为：" + (money + 10));
                        System.out.println("成功换购：1个苏泊尔炒菜锅");
                        break;
                    case 2:
                        System.out.println("您本次的消费金额为：" + (money + 10));
                        System.out.println("成功换购：欧莱雅爽肤水一瓶");
                        break;
                    case 3:
                        System.out.println("您本次的消费金额为：" + money);
                        break;
                }
            }else {
                System.err.println("请输入正确的数字！");
            }
        }
    }
}