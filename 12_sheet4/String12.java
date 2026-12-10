import java.util.Scanner;
public class String12 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s=sc.next();
        char[] arr=s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==','){
                arr[i]=' ';
            }else if(Character.isLowerCase(arr[i])){
                arr[i]=Character.toUpperCase(arr[i]);
            }else if(Character.isUpperCase(arr[i])){
                arr[i]=Character.toLowerCase(arr[i]);
            }
        }
        System.out.println(new String(arr));
        sc.close();
    }
}
