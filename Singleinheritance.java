
import java.util.*;
class Shapes{
static int  l,b;
public  void area(){ 
Scanner sc=new Scanner(System.in);
System.out.println("Enter the length and breadth");
l=sc.nextInt();
b=sc.nextInt();
}

}
class Rectangle extends Shapes{
void arear(){
System.out.println("The area of the rectangle is "+l*b);
}
}
public class Singleinheritance {
    public static void main(String arg[]){
        Rectangle sc=new Rectangle();
        sc.area();
        sc.arear();
    }
}
