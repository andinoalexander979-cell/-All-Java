import java.util.Scanner;
public class Demo4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入4位会员卡号：");
        int num = input.nextInt();
        int GeWei = num%10;
        int ShiWei = num/10%10;
        int BaiWei = num/100%10;
        int QianWei = num/1000;
        int zong =GeWei + ShiWei+ BaiWei +QianWei;
        System.out.println(zong);
        boolean PanDuan = zong >20;
        System.out.println("是幸运客户吗：" + PanDuan);
    }
}
