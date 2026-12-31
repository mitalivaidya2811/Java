import java.util.*;;
public class hashmap {
    public static void main(String[] args) {
        //country(key), population(value)
        HashMap<String,Integer> map=new HashMap<>();
        //insertion
        map.put("India",120);
        map.put("US",30);
        map.put("China",150);
        System.out.println(map);
        map.put("China",180);
        System.out.println(map);
        //search
        if(map.containsKey("China")){
            System.out.println("key is present in the map");
        }else{
            System.out.println("key is not present in the map");
        }
        System.out.println(map.get("China"));
        System.out.println(map.get("Indonesia"));
        //iteration
        // int arr[]={12,13,14};
        // for(int val:arr){
        //     System.out.print(val+" ");
        // }
        // System.out.println();
        for(Map.Entry<String,Integer> e: map.entrySet()){
            System.out.print(e.getKey()+" ");
            System.out.println(e.getValue());
        }
        // Set<String> keys=map.keySet();
        // for(String key:keys){
        //     System.out.println(key+" "+map.get(key));
        // }
        

        //remove
        map.remove("China");
        System.out.println(map);
    }
    
}