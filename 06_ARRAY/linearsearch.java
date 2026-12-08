import java.util.Scanner;
public class linearsearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of array: ");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for (int i = 0; i < size; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.print("enter the target: ");
        int target=sc.nextInt();
        boolean flag=false;//false means target mein nahi hai
        for (int i = 0; i < size; i++) {
            if(arr[i]==target){
                flag=true;//true means target array mein hai
                break;
            }
        }
        if(flag==true){
            System.out.println("Target exist in array");
        }else{
            System.out.println("Target does not exist in array");
        }
        sc.close();
    }
}
