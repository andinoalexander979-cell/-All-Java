import java.util.Scanner;

public class Demo6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 输入两个数字和运算符
        System.out.println("请输入两个数字和一个运算符（例如：5 3 +）：");
        double num1 = scanner.nextDouble();
        double num2 = scanner.nextDouble();
        char op = scanner.next().charAt(0);
        if (op == '+') {
            System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        }
        else if (op == '-') {
            System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        }
        else if (op == '*') {
            System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
        }
        else if (op == '/') {
            if (num2 == 0) {
                System.out.println("错误：除数不能为0");
            } else {
                System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
            }
        }
        else if (op == '%') {
            int intNum1 = (int)num1;
            int intNum2 = (int)num2;
            if (intNum2 == 0) {
                System.out.println("错误：取余运算的除数不能为0");
            } else {
                System.out.println(num1 + " % " + num2 + " = " +
                        intNum1 + " % " + intNum2 + " = " +
                        (intNum1 % intNum2));
            }
        }
        else {
            System.out.println("错误：不支持的运算符");
        }
    }
}