import java.util.Scanner;
public class Secondmax {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int T=sc.nextInt();
        int[] arr=new int[T];
        for (int i = 0; i < T; i++) {
            arr[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        // calculate max
        for (int i = 0; i < T; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        // calculate smax
         for (int i = 0; i < T; i++) {
            if(arr[i]>smax && arr[i]!=max){
                smax=arr[i];
            }
        }
        System.out.println(max);
        System.out.println(smax);
        sc.close();
    }
}
