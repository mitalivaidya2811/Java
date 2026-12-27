//static matlab vo cheez jo sabke liye accesible hai public ke tarah nahi static hum un properties ko batate hai jo class ke liye coomon hoti hai .jinko hum statiic banate hai unlo hum class ke naam se access kar te hai
class Children{
    String name;
    static String School ;
}
public class opps8 {
    public static void main(String[] args) {
        Children.School="JMV";
        Children children1=new Children();
        children1.name="Saniya";
        System.out.println(children1.School);
    }
}
