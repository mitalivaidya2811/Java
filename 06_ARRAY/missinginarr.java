public class missinginarr {
    int missingnum(int[] arr){
        long n=arr.length+1;
        long sum=n*(n+1)/2;
        long arrsum=0;
        for(int ele:arr){
            arrsum=arrsum+ele;
        }
        return(int) (sum-arrsum);
    }
    public static void main(String[] args) {
    missinginarr obj = new missinginarr();
    int[] arr ={1, 2, 4, 5}; 
    System.out.println(obj.missingnum(arr));
   
    }
}