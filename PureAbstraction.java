interface newclass{
    void animal();
    void eats();
}
interface newclass2 extends newclass{

}
class childclass implements newclass,newclass2{
    public void animal(){
        System.out.println("These is the abstract class called Animal....");
    }
    public void eats(){
        System.out.println("These is the abstract class called Eats...");
    }
}
public class PureAbstraction{
    public static void main(String arg[]){
        childclass c=new childclass();
        c.animal();
        c.eats();
    }
}
