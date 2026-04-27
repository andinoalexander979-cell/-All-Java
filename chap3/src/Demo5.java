import java.util.Scanner;
public class Demo5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入6位整数");
        int huiYuan = input.nextInt();
        System.out.print("请输入消费金额");
        int money = input.nextInt();
        int GeWei = huiYuan%10;
        int ShiWei = huiYuan/10%10;
        int BaiWei = huiYuan/100%10;
        int QianWei = huiYuan/1000;
        int zonhJi = GeWei+ShiWei+BaiWei+QianWei;
        if (zonhJi / 7 == 0 && money > 500 && BaiWei  / 2  == 1) {
            System.out.print("恭喜您中奖了！");
        }else{
            System.out.print("谢谢参与");
        }
    }
}
