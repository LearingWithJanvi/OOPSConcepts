import java.util.*;
public class OverloadingPolymorpism {
    public void area(int l,int b){
    
        System.out.println("The area of Reactangle is: "+l*b);
    }
    public void area(int r){
        System.out.println("The area of circle is :"+3.14*r*r);

    }
    public void area(){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the height and breadth");
        int b=sc.nextInt();
        int l=sc.nextInt();
        System.out.println("The area of triangle :"+0.5*l*b);
    }
    public static void main(String args[]){
        OverloadingPolymorpism s=new OverloadingPolymorpism();
        s.area();
        s.area(10,15);
        s.area(7);
    }
}
