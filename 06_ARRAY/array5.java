import java.util.Scanner;
public class array5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for (int i = 0; i < size; i++) {
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < size; i++) {
            if(arr[i]%2==0){
                arr[i]=arr[i]+10;
                System.out.println(arr[i]);
            }else{
                arr[i]=2*arr[i];
                System.out.println(arr[i]);
            }
        }
        sc.close();
    }    
}
