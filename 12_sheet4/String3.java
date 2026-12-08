import java.util.Scanner;
public class String3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String S=sc.next();
        String T=sc.next();
        System.out.println(S.length()+" "+T.length());
        System.out.println(S+" "+T);
        sc.close();
    }
}
