import java.util.Scanner;
public class Demo {
    public static void main(String[] args) {
        System.out.println("我行我素购物管理系统>  ");
        Scanner input = new Scanner(System.in);
        System.out.print("请输入四位会员号：");
        int num =input.nextInt();
        int random=(int)(Math.random());
        int baiWei = num/100%10;
        if(baiWei==random){
            System.out.print(num +"号客户是幸运客户，获得精美MP3一个");
        }else{
            System.out.print(num +"号客户，感谢您的支持！");
        }
    }
}
