import java.util.Scanner;
public class String10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        for (int i = 0; i < T; i++) {
            String s=sc.next();
            if(s.contains("101")||s.contains("010")){
                System.out.println("Good");
            }
            else{
                System.out.println("bad");
            }
        }
        sc.close();
    }
}
