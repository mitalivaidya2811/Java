package binarysearch;
import java.util.Scanner;
public class a {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<k;i++){
            int x=sc.nextInt();
            int low=0;
            int high=n;
            boolean ans=false;
            while(low<high){
                int mid=low+(high-low)/2;
                if(arr[mid]==x){
                    ans=true;
                    break;
                }else if(arr[mid]>=x){
                    high=mid;
                }else{
                    low=mid+1;
                }
            }
            if(ans){
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }
        }
        sc.close();
    }
}
