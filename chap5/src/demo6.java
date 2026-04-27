import java.util.Scanner;
public class demo6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int money = 0,shiFu,num,shuLiang, pai = 200,shots = 400,tiXu = 245;
        String answer = "y";
        while ("y".equals(answer)) {
            System.out.println("MyShooping管理系统 > 购物结算\n");
            System.out.println("*******************************************************");
            System.out.print("请选择购买的商品编号:");
            System.out.println("1.T恤\t\t2.网球鞋\t\t3.网球拍");
            System.out.println("*******************************************************");
            System.out.print("请输入商品编号：");
            num = input.nextInt();
            System.out.print("请输入购买数量：");
            shuLiang = input.nextInt();
            switch (num) {
                case 1:
                    System.out.println("T恤："+(tiXu+money)+"\t\t\t\t数量"+shuLiang+"\t\t\t合计$"+(tiXu*shuLiang));
                    money+=tiXu;
                    break;
                case 2:
                    System.out.println("网球鞋："+(shots+money)+"\t\t\t\t数量"+shuLiang+"\t\t\t合计$"+(shots*shuLiang));
                    money+=shots;
                    break;
                case 3:
                    System.out.println("网球拍："+(pai+money)+"\t\t\t\t数量"+shuLiang+"\t\t\t合计$"+(pai*shuLiang));
                    money+=pai;
                    break;
                default:
                    System.out.println("输入不合法");
                    continue;
            }
            System.out.println("应付金额："+money);
            System.out.print("实付：");
            shiFu = input.nextInt();
            System.out.println("找钱："+(shiFu-money));
            System.out.print("是否继续");
            answer = input.next();
            System.out.println("停止执行");
        }
    }
}
