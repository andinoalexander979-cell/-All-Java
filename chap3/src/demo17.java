import java.util.Scanner;

public class demo17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double total = 0;

        // 1. 选择套餐
        System.out.print("请输入套餐编号（A/B/C）：");
        String set = sc.next();

        // 外层判断套餐
        if (set.equalsIgnoreCase("A")) {
            total += 15;
        } else if (set.equalsIgnoreCase("B")) {
            total += 20;
        } else if (set.equalsIgnoreCase("C")) {
            total += 25;
        } else {
            System.out.println("套餐输入错误！");
            return;
        }

        // 2. 加料
        System.out.print("是否加鸡蛋？（y/n）：");
        String egg = sc.next();
        if (egg.equalsIgnoreCase("y")) {
            total += 2;
        }

        System.out.print("是否加香肠？（y/n）：");
        String sausage = sc.next();
        if (sausage.equalsIgnoreCase("y")) {
            total += 3;
        }

        System.out.print("是否加饮料？（y/n）：");
        String drink = sc.next();
        if (drink.equalsIgnoreCase("y")) {
            total += 4;
        }

        // 3. 输出结果
        System.out.println("总价为：" + total + "元");
    }
}