package binarysearch;
import java.util.*;
public class d {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int q=sc.nextInt();
        for (int i = 0; i < q; i++) {
            int L=sc.nextInt();
            int R=sc.nextInt();
            //lower bound
            int low=0;
            int high =arr.length;
            while (low<high) {
                int mid=low+(high-low)/2;
                if(arr[mid]>=L){
                    high=mid;
                }else{
                    low=mid+1;
                }
            }
            int lowerbound=low;
            //upperbound
            low=0;
            high=arr.length;
            while (low<high) {
                int mid =low+(high-low)/2;
                if(arr[mid]>R){
                    high=mid;
                }else{
                    low=mid+1;
                }
            }
            int upperbound=low;
            System.out.print(upperbound-lowerbound+" ");
        }
        sc.close();
    }
}
