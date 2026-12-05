import java.util.Scanner;
public class firstdigit {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int X=sc.nextInt();
        while(X>=10){
            X=X/10;
        }
        if(X%2==0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
        sc.close();
    }
}
