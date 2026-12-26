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
// class EquilateralTriangle extends Triangle1{
//     public void area(int l,int h){
//         System.out.println(1/2*l*h);
//     }
// }
// public class opps5{

// }

//hierarchial inheritance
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
class Circle extends Shape1{
    public void area(int r){
        System.out.println((3.14)*r*r);
    }
}
public class opps5{
    public static void main(String[] args) {
      Triangle1 t1=new Triangle1();
       t1.area(22,48);
       Circle c1=new Circle();
       c1.area(6);
    }
}


