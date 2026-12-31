import java.util.HashSet;
import java.util.Iterator;
public class hashset {
    public static void main(String[] args) {
        //creation
        HashSet<Integer> set=new HashSet<Integer>();
        //insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);
        //size
        System.out.println("The size of set is:"+set.size());
        //print all elements
        System.out.println(set);
        // //search-contains
        // if(set.contains(1)){
        //     System.out.println("set contains 1");
        // }
        // if(!set.contains(6)){
        //     System.out.println("does not cotains 6");
        // }
        // //delete 
        // set.remove(1);
        // if(!set.contains(1)){
        //     System.out.println("we deleted 1");
        // }

        //iterator
        Iterator it=set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
