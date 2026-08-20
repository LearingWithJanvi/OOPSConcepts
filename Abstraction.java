//These is not the pure abstraction
//In the pure abstraction class the constructors and the method are not define .
//The members are compulsorily abstract.
//These is shown in PureAbsrtaction file.

abstract class newclass{
    abstract void animal();
    public void eat(){
        System.out.println("The animal is barking....");

    }
    newclass(){
        System.out.println("These is the newclass Constructor..");
    }
}
class childclass extends newclass{
        public void animal(){
            System.out.println("These is the Absract method animal!!");
        }

}
public class Abstraction {
    public static void main(String args[]){
        newclass s1=new childclass();
        s1.animal();
        childclass s= new childclass();
        s.animal();
        s.eat();
    }
}
