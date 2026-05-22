/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classwork2;

/**
 *
 * @author BENEDICT
 */
import java.util.Scanner;
public class Classwork2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       Scanner input = new
Scanner(System.in);
       
  System.out.println("=== SIMPLE CALCULATOR ==="); 
  
   System.out.print("Enter first number: ");
        double num1 = input.nextDouble();
        double num2 = input.nextDouble();
    
   
               
          System.out.println("Choose operation: + - * /");
          char op =
                  input.next().charAt(0);
          double result;
           if (op == '+') {
              result = num1 + num2;
          }
           else if (op == '-') {
              result = num1 - num2;
          }
          else if (op == '*') {
              result = num1 * num2;
          }
          else if (op == '/') {
              result = num1 / num2;
          }
          else {
              System.out.println("Invalid operation");
              return;
          }
           
            System.out.println("Result = " + result);
    }
}    
          
          
   
    

