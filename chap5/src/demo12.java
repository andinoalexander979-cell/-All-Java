import java.util.Scanner;

public class demo12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int answer = 123456, num;
        int count = 1;
        do {
            System.out.println("请输入密码");
            num = input.nextInt();
            if (num == answer) {
                System.out.println("登录成功");
                return;
            } else {
                if (count >= 3) {
                    System.out.println("账号已锁定");
                    break;
                }
                System.out.println("密码错误，请重新输入");
                count++;
            }
        } while (true);
    }
}