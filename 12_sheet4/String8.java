import java.util.Scanner;

public class String8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-- >0){
            String s=sc.next();
            if(s.length()>10){
                char first=s.charAt(0);
                char last=s.charAt(s.length()-1);
                int count=s.length()-2;
                System.out.println(first+""+count+""+last);
            }else{
                System.out.println(s);
            }
        }
        sc.close();
    }
}
