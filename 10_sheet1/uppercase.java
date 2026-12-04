import java.util.Scanner;
public class uppercase {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        char X=sc.next().charAt(0);
        if(X>='a'&&X<='z'){
           X=(char)(X-32);
        }else{
           X=(char)(X+32); 
        }
        System.out.println(X);
        sc.close();
    }
}
