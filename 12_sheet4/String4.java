import java.util.Scanner;
public class String4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String S=sc.nextLine();
        int index=S.indexOf("\\");
        System.out.println(S.substring(0,index));
        sc.close();
    }
}
