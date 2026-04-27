import java.util.Scanner;

public class demo14 {
    public static void main(String[] args) {
        Scanner  input  = new Scanner(System.in);
        String answer = "yes";
        do {
            System.out.println("上午阅读");
            System.out.println("下午考试");
            System.out.println("是否合格");
            answer = input.next();
        }while (!"yes".equals(answer));
        System.out.println("合格！" );
    }
}
