interface Animals{
   public  void walk();
}

interface Herbivore{
    public void eats();
}
class Cow implements Animals,Herbivore{
    public void walk(){
        System.out.println("walks on four legs");
    }
    public void eats(){
        System.out.println("eats only plants");
    }
}
public class opps7 {
    public static void main(String[] args) {
        Cow cow1=new Cow();
        cow1.walk();
        cow1.eats();
    }
}
