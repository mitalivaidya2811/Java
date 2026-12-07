import java.util.Scanner;
public class basicarry3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int [] arr=new int[7];
        //default values
        for(int i=0;i<7;i++){
            System.out.print(arr[i]+" ");
        }
        //input
       for(int i=0;i<7;i++){
           arr[i]=sc.nextInt();
        } 
        //output
        for(int i=0;i<7;i++){
            System.out.print(2*arr[i]+" ");
        }
        sc.close();
    }
}
