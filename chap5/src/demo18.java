import java.util.Scanner;

public class demo18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 1;
        int max = 0;
        int min = 100;
        while (num != 0) {
            System.out.print("请输入数字(输入0结束): ");
            num = sc.nextInt();
            if (num != 0) {
                if (num > max) {
                    max = num;
                }
                if (num < min) {
                    min = num;
                }
            }
        }

        // 输出结果
        System.out.println("最大值：" + max);
        System.out.println("最小值：" + min);
        sc.close();
    }
}