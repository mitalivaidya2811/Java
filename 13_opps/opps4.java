class Shape{
    String colour;
}
class Triangle extends Shape{
    public void printColour(){
        System.out.println(this.colour);
    }
}
public class opps4 {
    public static void main(String[] args) {
        Triangle t1=new Triangle();
        t1.colour="red";
        t1.printColour();
    }
    
}