import java.util.Scanner;
public class k {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            String s1=sc.next();
            String s2=sc.next();
            int N= Math.max(s1.length(), s2.length());
            int x=0;
            char[] ans=new char[s1.length()+s2.length()];
            for (int i = 0; i < N; i++) {
                if(i<s1.length()){
                    ans[x++]=s1.charAt(i);
                }
                if(i<s2.length()){
                    ans[x++]=s2.charAt(i);
                }
            }
            System.out.println(new String(ans));
        }
        sc.close();
    }
}
