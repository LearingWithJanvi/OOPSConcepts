import java.util.*;
class Parent{
     int n,m;
  public void input(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Numbers:");
        n=sc.nextInt();
        m=sc.nextInt();
    }
}

class child1 extends Parent{
    public void area(){
        System.out.println("The area of triangle is:"+0.5*n*m);;


    }
}
class child2 extends Parent{
    public void area(){
        System.out.println("The area of rectangle is :"+n*m);
    }
}
public class HeirarchialInheritance {
  public static void main(String agr[]){
    child1 a=new child1();
    a.input();
    a.area();
    child2 b=new child2();
    b.input();
    b.area();
  }

}

