class Animal{
    public void landanimal(){
        System.out.println("The given class is the parent class named ANIMAL");
    }
    
}
class Reptile extends Animal{
    public void landanimal(){
        System.out.println("The given class is the child class of ANIMAL named REPTILE");
        super.landanimal();
    } 
}
class Mammal extends Animal{
    public void landanimal(){
        System.out.println("The given class is the child class of the ANIMAL named MAMMAL");
        super.landanimal();
    }
}
class human extends Mammal{
    public void landanimal(){
        System.out.println("These is the child class of MAMMAL named HUMAN");
        super.landanimal();
    }
}
public class HybridInheritance {
    public static void main(String args[]){
        human sd=new human();
        sd.landanimal();
        Reptile sa =new Reptile();
        sa.landanimal();
    }
}
