public class Constructor{
      int n,m;
    Constructor(){
      
        System.out.println("Default Constructor is called");
    }
    Constructor(int n,int m){
        this.n=n;
       this.m=m;
        System.out.println("\nParameterised constructor is called\n The parameters are "+n+" and "+m);

    }
    Constructor(Constructor s1){
        int a=s1.n;
        int b=s1.m;
        System.out.println("\n Copy Constructor is called \n the parameters of copy constructor are "+a+" "+b);
    }
    
    public static void main(String arg[]){
        Constructor con=new Constructor();
        Constructor n=new Constructor(5,7);
        Constructor m=new Constructor(n);
        

    }
}