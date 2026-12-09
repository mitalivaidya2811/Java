import java.util.Scanner;
public class String7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s=sc.next();
        long sum=0;
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            int digit=ch-'0';
            sum=sum+digit;
        }
        System.out.println(sum);
         sc.close();
    }
   
}
