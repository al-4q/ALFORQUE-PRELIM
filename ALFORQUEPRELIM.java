
package alforqueprelim;

import java.util.Scanner;

public class ALFORQUEPRELIM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float price, tot;
        int quant;        
        
        System.out.print("Enter price of item: ");
        price = sc.nextFloat();
        
        System.out.print("Enter quatity: ");
        quant = sc.nextInt();
        
        tot = price * quant;
        
        System.out.println("Total amount: "+tot);
    }
    
}
