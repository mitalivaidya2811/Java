package binarysearch;
import java.util.Arrays;
import java.util.Scanner;

public class binary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={1,3,5,5,5,7,9};
        int x=10;
        Arrays.sort(arr);
        int low =0;
        int high=arr.length-1;
        boolean ans=false;
        while(low<=high){
            int mid=low+(low-high)/2;
            if(arr[mid]==x){
                ans=true;
                break;
            }else if(arr[mid]<x){
                    low=mid+1;
            }else{
                    high=mid-1;
                 }
        }
        if(ans){
            System.out.println("yes");
        }else{
            System.out.println("No");
        }
    }
}
