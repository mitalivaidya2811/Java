import java.util.Scanner;
public class summation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long N=sc.nextInt();
        long M=sc.nextInt();
        long result=(N%10)+(M%10);
        System.out.println(result);
        sc.close();
    }
}
