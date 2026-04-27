import java.util.Scanner;
public class demo7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("你获得了几等奖");
        int mingCi = input.nextInt();
        switch (mingCi){
            case 1:
                System.out.println("一个月夏令营");
                break;
            case 2:
                System.out.println("电脑一部");
                break;
            case 3:
                System.out.println("硬盘一个");
            default:
                System.out.println("没有奖励");
                break;
        }
    }
}
