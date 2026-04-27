import java.util.Scanner;

public class demo5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("你合格了嘛：");
        String answer = input.next();
        while ("no".equals(answer)){
            System.out.println("上午阅读");
            System.out.println("下午英语");
            System.out.println("晚上编程");
            System.out.println("你合格了嘛");
            answer = input.next();
        }
    }
}
