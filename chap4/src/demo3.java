import java.util.Scanner;

public class demo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入第一个数：");
        double num1 = sc.nextDouble();

        System.out.print("请输入运算符（+ - * /）：");
        String op = sc.next();

        System.out.print("请输入第二个数：");
        double num2 = sc.nextDouble();

        double result = 0;

        switch (op) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("除数不能为0！");
                    return; // 直接结束程序
                }
                break;
            default:
                System.out.println("运算符输入错误！");
                return;
        }

        System.out.println("计算结果为：" + result);
    }
}