import java.util.Scanner;
public class demo2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int TiXu = 490;
        int shots = 570;
        int pai = 320;
        double ZheKou = 0.8;
        double ShiJi = 1500;
        System.out.println("*****消费单*****");
        System.out.println("购买物品\t\t单价\t\t个数\t\t金额");
        System.out.println("T恤\t\t\t￥245\t\t2\t\t￥490");
        System.out.println("网球鞋\t\t￥570\t\t1\t\t￥570");
        System.out.println("网球拍\t\t￥320\t\t1\t\t￥320");
        System.out.println("\n折扣：\t\t8折");
        System.out.println("消费总金额：" + ((TiXu + shots + pai) * ZheKou));
        int pay = input.nextInt();
        System.out.println("找钱:"+ (ShiJi-(TiXu + shots + pai) * ZheKou));
        System.out.println("获得积分："+1104/100*3);
    }
}