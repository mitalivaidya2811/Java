package binarysearch;

import java.util.Scanner;

public class c {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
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
            while(low<high){
                int mid=low+(high-low)/2;
                if(arr[mid]>=x){
                    high=mid;
                }else{
                    low=mid+1;
                }
            }
            
            System.out.println(low+1);
        }
        sc.close();
    }

}
