abstract class Animal{
    abstract void walk();
    public void eats(){
        System.out.println("Animal eats");
    }
    Animal(){
        System.out.println("you are creating a Animal");
    }
}
class Horse extends Animal{
    public void walk(){
        System.out.println("walks on four legs");
    }
    Horse(){
        System.out.println("horse created");
    }
}
class Chicken extends Animal{
    public void walk(){
        System.out.println("walks on two legs");
    }
}
public class opps6 {
    public static void main(String[] args) {
        Horse horse1=new Horse();
        horse1.walk();
        horse1.eats();
    }
}
