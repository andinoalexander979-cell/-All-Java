import java.util.Random;
import java.util.Scanner;

public class demo24 {
    public static void main(String[] args) {
        Scanner input = new   Scanner(System.in);
        Random r = new Random();
        int num = r.nextInt(101);
        int num1 = 0;
        int count = 0;
        do {
            System.out.print("请输入一个数字:");
            num1 = input.next();
            if (num1 >num){
                System.out.println("大了");
            }else if (num1<num){
                System.out.println("小了");
            }else {
                System.out.println("恭喜你，猜对了");
            }
            count++;
        }while (num1!=num);
        System.out.println("你猜测的次数为："+count);
    }
}
