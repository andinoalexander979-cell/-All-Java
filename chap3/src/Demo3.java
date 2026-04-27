import java.util.Scanner;
public class Demo3 {
    public static void main(String[] args) {
        System.out.println(" 我行我素购物管理系统 > 客户信息管理 > 添加客户信息");
        Scanner input = new Scanner(System.in);
        System.out.print("\n请输入会员号（四位整数）：");
        int huiYuan = input.nextInt();
        if (huiYuan > 9999 || huiYuan < 1000) {
            System.out.print("会员号不合法");
        }else {
            System.out.print("请输入会员生日（月/日 用两位数字来表示）：");
            String birthday = input.next();
            System.out.print("请输入积分");
            int jiFen = input.nextInt();
            System.out.print("已录入的会员信息是:");
            System.out.println("\n" + huiYuan + "     " + birthday + "   " + jiFen);
        }
    }
}
