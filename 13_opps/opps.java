class Pen{
    String colour;
    String type;
    public void write(){
        System.out.println("Writing something");
    }
    public void printColour(){
        System.out.println(this.colour);
    }
}

public class opps {
    public static void main(String[] args) {
        Pen pen1=new Pen();
        pen1.colour="Blue";
        pen1.type="Gel";
        pen1.write();
        pen1.printColour();
        Pen pen2=new Pen();
        pen2.colour="Black";
        pen2.type="Ballpoint";
        pen2.write();
        pen2.printColour();
    }
}
