import java.util.Scanner;

public class demo14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入密码：");
        String password = sc.nextLine();

        if (password.equals("123456")) {
            System.out.println("登录成功");
        } else {
            System.out.println("密码错误，请重试");
        }

        sc.close();
    }
}