// single level inheritance
// class Shape1{
//     public void area(){
//         System.out.println("displays area");
//     }
// }
// class Triangle1 extends Shape1{
//     public void area(int l,int h){
//         System.out.println(1/2*l*h);
//     }
// }
// public class opps5 {
    
// }


// multilevel inheritance
class Shape1{
    public void area(){
        System.out.println("displays area");
    }
}
class Triangle1 extends Shape1{
    public void area(int l,int h){
        System.out.println(1/2*l*h);
    }
}
class EquilateralTriangle extends Triangle1{
    public void area(int l,int h){
        System.out.println(1/2*l*h);
    }
}
public class opps5{

}

//hierarchial inheritance


