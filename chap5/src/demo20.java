import java.util.Scanner;
public class demo20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0.0; //先定义一个浮点数total，用于计算总数
        int choice;//然后定义一个整数 用于你要选择的商品的编号
        System.out.println("===== 商品菜单 =====");//然后用print输出菜单
        System.out.println("1：矿泉水 2 元");
        System.out.println("2：面包 5 元");
        System.out.println("3：牛奶 8 元");
        System.out.println("====================");
        do {//然后用do while结构 创建无限循环
            System.out.print("\n请选择商品编号（输入0结束）：");
            choice = sc.nextInt();
            if (choice == 0) {
                break;
            }
            int num;
            do {
                System.out.print("请输入购买数量：");
                num = sc.nextInt();
                if (num < 1) {
                    System.out.println("数量必须≥1，请重新输入！");
                }
            } while (num < 1);
            switch (choice) {
                case 1: total += 2 * num; break;
                case 2: total += 5 * num; break;
                case 3: total += 8 * num; break;
                default: System.out.println("无效商品");
            }
        } while (choice != 0);
        double finalPrice;
        System.out.println("\n原价总计：" + total + " 元");
        if (total >= 30) {
            finalPrice = total * 0.8;
            System.out.println("满30元，打8折");
        } else {
            finalPrice = total;
            System.out.println("未满30元，不打折");
        }
        System.out.println("应付金额：" + finalPrice + " 元");
        double pay;
        do {
            System.out.print("请输入实付金额：");
            pay = sc.nextDouble();
            if (pay < finalPrice) {
                System.out.println("金额不足，请重新输入！");
            }
        } while (pay < finalPrice);
        double change = pay - finalPrice;
        System.out.println("找零：" + change + " 元");
        sc.close();
    }
}