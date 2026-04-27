import java.util.Scanner;

public class demo10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入天气（晴天/雨天/阴天）：");
        String weather = sc.next();
        System.out.print("请输入意愿（看电影/逛街/吃饭）：");
        String want = sc.next();

        String place = "";

        switch (weather) {
            case "晴天":
                place = switch (want) {
                    case "看电影" -> "电影院";
                    case "逛街" -> "公园";
                    case "吃饭" -> "西餐厅";
                    default -> place;
                };
                break;
            case "雨天":
                place = switch (want) {
                    case "看电影" -> "电影院";
                    case "逛街" -> "商场";
                    case "吃饭" -> "中餐厅";
                    default -> place;
                };
                break;
            case "阴天":
                place = switch (want) {
                    case "看电影" -> "电影院";
                    case "逛街" -> "书店";
                    case "吃饭" -> "日料店";
                    default -> place;
                };
                break;
            default:
                System.out.println("请输入正确的");
        }
        System.out.println("最终地点：" + place);
    }
}