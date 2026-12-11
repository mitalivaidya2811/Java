public class missinginarr {
    int missingnum(int[] arr){
        int n=arr.length+1;
        int sum=n*(n+1)/2;
        int arrsum=0;
        for(int ele:arr){
            arrsum=arrsum+ele;
        }
        return sum-arrsum;
    }
    public static void main(String[] args) {
    missinginarr obj = new missinginarr();
    int[] arr = {1, 2, 4, 5};
    System.out.println(obj.missingnum(arr));
    }
}