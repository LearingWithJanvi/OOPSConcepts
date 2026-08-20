 class newclass{
     protected String email;
     private String password;
     String rollno;//Default
     public String name;
     public String setpass(String pass){
        this.password=pass;
        return pass;
     }
     public void getpass(){
        System.out.println("Password :"+password);
     }

}
public class AccessSpecifiers {
    public static void main(String arg[]){
        newclass n =new newclass();
        n.name ="Janvi";
        n.rollno="60";
        n.email="janvithakre@gmail.com";
        n.setpass("ABCD");
        n.getpass();
         System.out.println("Name :"+n.name); 
         System.out.println("Email :"+n.email); 
         System.out.println("Rollno :"+n.rollno);

    }
}
