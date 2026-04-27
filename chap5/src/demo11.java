import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class demo11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i = 0, num;

        do {
            System.out.println("请输入一个数字");
            num = input.nextInt();
            if(num ==-99){
                System.out.println("程序结束");
                break;
            }
            if (num > 0) {
                System.out.println("正数");
            } else if (num < 0) {
                System.out.println("负数");
            } else {
                System.out.println("0");
            }
        }while (num != -99);
    }
}
