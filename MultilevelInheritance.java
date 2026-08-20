import java.util.*;
class Shape{
int n,h;
void input(){
System.out.println("Entre the length and breadth :");
Scanner sc= new Scanner(System.in);
n=sc.nextInt();
h=sc.nextInt();

}
}
class Rectangle extends Shape{
void areaR(){
    System.out.println("The area of rectangle is :"+n*h);
}
}
class triangle extends Rectangle{
    void areaT(){
System.out.println("The area of the triangle :"+0.5*n*h);
}
}
public class MultilevelInheritance {
    public static void main(String args[]){
        triangle a=new triangle();
        a.input();
        a.areaR();
        a.areaT();
    }
}
