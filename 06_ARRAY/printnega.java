import java.util.Scanner;
public class printnega {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the size of array: ");
        int n=sc.nextInt();
        int[] arr= new int[n];
        System.out.print("enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
         for (int i = 0; i < n; i++) {
            if(arr[i]<0){
                System.out.println(arr[i]+" ");
            }
        }
        sc.close();
    }
}
