import java.util.Scanner;

public class demo21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 总金额（原价）
        double totalPrice = 0.0;
        String choice;

        // 1. do-while循环：重复购买，输入n结束
        do {
            // 打印商品菜单
            System.out.println("=====商品菜单=====");
            System.out.println("1：T恤 245 元");
            System.out.println("2：网球鞋 399 元");
            System.out.println("3：网球拍 1299 元");
            System.out.println("输入n结束购买");
            System.out.print("请选择商品编号：");

            choice = scanner.next();

            // 判断是否结束购买
            if (choice.equalsIgnoreCase("n")) {
                System.out.println("结束购买，开始结算~");
                break;
            }

            // 2. switch判断商品价格，累加总金额
            switch (choice) {
                case "1":
                    totalPrice += 245;
                    System.out.println("已添加：T恤，单价245元");
                    break;
                case "2":
                    totalPrice += 399;
                    System.out.println("已添加：网球鞋，单价399元");
                    break;
                case "3":
                    totalPrice += 1299;
                    System.out.println("已添加：网球拍，单价1299元");
                    break;
                default:
                    System.out.println("输入错误，请重新选择！");
            }
            System.out.println("------------------------");

        } while (true); // 无限循环，直到输入n退出

        // 3. 多层if判断折扣，计算折后价
        double discountPrice;
        if (totalPrice >= 2000) {
            discountPrice = totalPrice * 0.7;
            System.out.println("享受7折优惠");
        } else if (totalPrice >= 1000) {
            discountPrice = totalPrice * 0.8;
            System.out.println("享受8折优惠");
        } else if (totalPrice >= 500) {
            discountPrice = totalPrice * 0.9;
            System.out.println("享受9折优惠");
        } else {
            discountPrice = totalPrice;
            System.out.println("不享受折扣");
        }

        // 4. 输入实付金额，精确计算找零（解决double精度问题）
        System.out.print("请输入实付金额：");
        double pay = scanner.nextDouble();
        // 精确计算：乘以100转整数计算，再转回double，避免精度丢失
        double change = (Math.round(pay * 100) - Math.round(discountPrice * 100)) / 100.0;

        // 5. 输出结算信息
        System.out.println("\n=====购物结算单=====");
        System.out.printf("商品原价：%.2f 元\n", totalPrice);
        System.out.printf("折后价格：%.2f 元\n", discountPrice);
        System.out.printf("实付金额：%.2f 元\n", pay);
        // 判断找零是否合法
        if (change >= 0) {
            System.out.printf("找零金额：%.2f 元\n", change);
        } else {
            System.out.printf("金额不足，还差：%.2f 元\n", -change);
        }

        scanner.close();
    }
}