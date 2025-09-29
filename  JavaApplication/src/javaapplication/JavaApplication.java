
package javaapplication;


import java.util.Scanner;

/**
 *
 * @author RC_Student_Lab
 */
public class JavaApplication {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         int [][] Runs={
             {500, 3800,4200},
             {3500, 3700,3900},
             {6200, 5000,5200},
             
         };
          String[] batsmen={"Jacques Kallis", "Hashim Amla", "AB De Villiers"};
          String[] Stadium={"Kingsmead","St Georges","Wanders"};
          
          System.out.println(" SA CRICKETER APPLICATION ");
          System.out.println("--------------------------------------------------------------------------------------------------");
          Scanner sc= new Scanner(System.in);
          System.out.print("Enter the number runs scored by Jacques kallis at KINGSMEAD : ");
          int JacquesNumber=sc.nextInt();
          
          System.out.print("Enter the number runs scored by Hashim Amla at KINGSMEAD : ");
          int HashimNumber=sc.nextInt();
          
          System.out.print("Enter the number runs scored by AB de Villiers at KINGSMEAD : ");
          int ABNumber=sc.nextInt();
          
          System.out.print("Enter the number runs scored by Jacques kallis at ST GEORGES : ");
           int kallisNumber=sc.nextInt();
           
          System.out.print("Enter the number runs scored by Hashim Amla at ST GEORGES : ");
          int AmlaNumber=sc.nextInt();
          
          System.out.print("Enter the number runs scored by AB de Villiers at ST GEORGES : ");
          int deNumber=sc.nextInt();
          
          System.out.print("Enter the number runs scored by Jacques kallis at WANDERERS : ");
          int JkNumber=sc.nextInt();
          
          System.out.print("Enter the number runs scored by Hashim Amla at WANDERERS : ");
          int HaNumber=sc.nextInt();
          
          System.out.print("Enter the number runs scored by AB de Villiers at WANDERERS : ");
          int vNumber=sc.nextInt();
          
          
          System.out.println("--------------------------------------------------------------------------------------------------");
          
          System.out.println(" RUNS SCORED REPORT ");
          
          System.out.println("--------------------------------------------------------------------------------------------------");
          
          
          System.out.println("Jacques Kallis runs scored at KINGSMEAD : " + JacquesNumber);
          System.out.println("Jacques Kallis runs scored at KINGSMEAD : " + kallisNumber);
          System.out.println("Jacques Kallis runs scored at KINGSMEAD : " + JkNumber);
          
          System.out.println();
          
          
          System.out.println("Hashim Amla runs scored at KINGSMEAD : " + HashimNumber);
          System.out.println("Hashim Amla runs scored at KINGSMEAD : " + AmlaNumber);
          System.out.println("Hashim Amla runs scored at KINGSMEAD : " + HaNumber);
          
          System.out.println();
          
          System.out.println("AB de Villiers runs scored at KINGSMEAD : " + ABNumber);
          System.out.println("AB de Villiers runs scored at KINGSMEAD : " + deNumber);
          System.out.println("AB de Villiers runs scored at KINGSMEAD : " + vNumber);
          
         // ---- TOTAL RUNS AT EACH STADIUM ----
          int totalKingsmead = JacquesNumber + HashimNumber + ABNumber;
          int totalStGeorges = kallisNumber + AmlaNumber + deNumber;
          int totalWanderers = JkNumber + HaNumber + vNumber;

          System.out.println("--------------------------------------------------------------------------------------------------");
          System.out.println(" TOTAL RUNS AT STADIUMS ");
          System.out.println("--------------------------------------------------------------------------------------------------");

         System.out.println("KINGSMEAD   " + totalKingsmead);
         System.out.println("ST GEORGES  " + totalStGeorges);
         System.out.println("WANDERERS   " + totalWanderers);
         System.out.println();
         
         System.out.println("STADIUM WITH THE MOST RUNS : WANDERERS");



    }
    
}
