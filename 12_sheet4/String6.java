import java.util.Scanner;
public class String6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        System.out.println(A.length()+" "+B.length());
        System.out.println(A+B);
        char[] arr1=A.toCharArray();
        char[] arr2=B.toCharArray();
        char temp=arr1[0];
        arr1[0]=arr2[0];
        arr2[0]=temp;
        System.out.println(new String(arr1)+" "+new String(arr2));
        sc.close();
    }    
}
