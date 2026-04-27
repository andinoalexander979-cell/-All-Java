import java.util.Random;
import java.util.Scanner;
public class demo9 {
    public static void main(String[] args) {
        Random random = new Random();
        int targetNum = random.nextInt(50) + 1;
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        System.out.println("===== 猜数字游戏 =====");
        System.out.println("我已经生成了一个1~50之间的随机数，快来猜猜看吧！");
        while (true) {
            System.out.print("请输入你猜测的数字：");
            int guessNum = scanner.nextInt();
            count++;
            if (guessNum > targetNum) {
                System.out.println("猜大了！再试试~");
            } else if (guessNum < targetNum) {
                System.out.println("猜小了！再试试~");
            } else {
                System.out.println("恭喜猜对了！");
                System.out.println("你一共猜测了 " + count + " 次");
                break;
            }
        }
    }
}