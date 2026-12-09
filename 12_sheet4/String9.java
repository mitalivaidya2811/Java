import java.util.Scanner;
public class String9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s=sc.next();
        int left=0;
        int right=s.length()-1;
        boolean ans=true;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                ans=false;
                break;
            }
            left++;
            right--;
        }
        if(ans){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
        sc.close();
    }
}
