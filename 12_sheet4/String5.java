import java.util.Scanner;
public class String5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String X=sc.next();
        String Y=sc.next();
        if(X.compareTo(Y)<=0){
            System.out.println(X);
        }else{
            System.out.println(Y);
        }
        sc.close();
    }
}
