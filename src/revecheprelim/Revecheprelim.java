
package revecheprelim;

import java.util.Scanner;

public class Revecheprelim {

    public static void main(String[] args) {
       
       Scanner sc = new Scanner(System.In)
                

        System.out.println("Enter hourly wage");
        double wage= sc.Doublenextln();
        System.out.println("Enter hours worked");
        int worked= sc.nextInt();
       
        float totalpay;
        
        totalpay = wage*worked;
        
            System.out.println("Total Daily Pay"+ totalpay);
        
    }
    
}
        
        
                
                
    
    

