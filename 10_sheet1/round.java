import java.util.Scanner;
public class round {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double A= sc.nextInt();
        double B= sc.nextInt();
        double result = A/B;
        System.out.println("floor"+" "+(long)A+" "+"/"+" "+(long)B+" "+"="+(int)Math.floor(result));
        System.out.println("ceil"+" "+(long)A+" "+"/"+" "+(long) B+" "+"="+(int )Math.ceil(result));
        System.out.println("round"+" "+(long)A+" "+"/"+" "+(long)B+" "+"="+Math.round(result));
        sc.close();
    }
}
