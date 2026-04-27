import java.util.Random;
import java.util.Scanner;

public class demo19 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        Random r = new Random();
        String dongWu ,user;
        int fenShu=0;
        do {
            System.out.println("请输入你要出战的动物：老虎，鸡，虫子。输入“结束”结束游戏");
            user= input.next();
            if ("结束".equals(user)){
                break;
            }
            int num = r.nextInt(3)+1;
            if (num==1){
                dongWu="老虎";
            }else if (num==2){
                dongWu="鸡";
            }else {
                dongWu="虫子";
            }
            if(user.equals(dongWu)){
                System.out.println("平局");
            }else if (user.equals("老虎")&&dongWu.equals("鸡")||user.equals("鸡")&&dongWu.equals("虫子")||user.equals("虫子")&&dongWu.equals("老虎")){
                fenShu+=10;
                System.out.println("你赢了！对方出战的是："+dongWu+",当前分数是："+fenShu);
            }else{
                fenShu-=10;
                System.out.println("你输了！对方出战的是："+dongWu+",当前分数是："+fenShu);
            }
        }while (true);
        System.out.println("游戏结束，你的最终分数是："+fenShu);
    }
}