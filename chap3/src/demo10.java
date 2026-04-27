import java.util.Scanner;

public class demo10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("是否为本校学生（是/否）：");
        String isStudent = sc.next();

        if (isStudent.equals("否")) {
            System.out.println("非本校学生，禁止通行");
        } else if (isStudent.equals("是")) {
            System.out.print("是否为上课时间（是/否）：");
            String isClassTime = sc.next();

            if (isClassTime.equals("是")) {
                System.out.println("上课时间，禁止通行");
            } else {
                System.out.println("允许通行");
            }
        } else {
            System.out.println("输入错误");
        }

        sc.close();
    }
}