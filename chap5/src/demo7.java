import java.util.Scanner;
public class demo7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double money = 0;
        System.out.println("1. 笔记本 5 元 2. 钢笔 8 元 3. 橡皮 2 元");
        int book = 5,pen =8, xiangPi= 2 ,shuLiang=1 ;
        String i = "y";
        while ("y".equals(i)){
            System.out.print("请输入商品编号：");
            int num = input.nextInt();
            System.out.print("请输入商品数量：");
            shuLiang = input.nextInt();
            switch (num){
                case 1:
                    money+=book*shuLiang;
                    break;
                case  2:
                    money+=pen *shuLiang;
                    break;
                case 3:
                    money+=xiangPi *shuLiang;
                    break;
                default:
                    System.out.println("请重新输入商品编号");
                    continue;
               }
            }
        if (money>=20){
            money = money*0.9;
            System.out.print("是否继续购买：");
            i = input.next();
        }
        System.out.println(money);
    }
}
