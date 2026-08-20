import java.util.*;
public class practice{
    public static void main(String art[]){
        Scanner df=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=df.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }        
    
    }        
}