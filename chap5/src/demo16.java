public class demo16 {
    public static void main(String[] args) {
        int num=0,i=1;
        do {
            if(i % 2!=0){
                num+=i;
            }
            i++;
        }while (i<=100);
        System.out.println(num);
    }
}
