/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classwork;

/**
 *
 * @author BENEDICT
 */

import java.util.Scanner;
public class Classwork {
    
    
    static Scanner input = new Scanner(System.in);
    
    
    static String[] names = new String[100];
    static double[] totals = new double[100];
    static double[] averages = new double[100];
    static String[] grades = new String[100];
    private static int count;
   
  
    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        // TODO code application logic here
        int option;
        
        
        do{
            System.out.println("\n===== STUDENT RESULT SYSTEM=====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            
            System.out.print("Choose option");
            
            option = input.nextInt();
            
            input.nextLine();
                    
            switch (option) {
                case 1 -> addstudent();
                case 2 -> viewstudent();
                case 3 -> searchstudnt();
                case 4 -> System.out.println("Program closed");
                default -> System.out.println("Invalid option");
            }
        }
        
        while(option != 4);
    }
    
    
    public static void addstudents() {
        System.out.println("Enter student name: ");
        
        String name = input.nextLine();
        
        System.out.print("Enter Math marks: ");
        double math =input.nextDouble();
        
         System.out.print("Enter English marks: ");
        double english =input.nextDouble();
        
         System.out.print("Enter Science marks: ");
        double science =input.nextDouble();
        
        input.nextLine();
        
        
        
        double total = math + english + science;
        double average = total/ 3;
        
        
        
        String grade = calculateGrade(average);
        int count = 0;
        
        names[count] = name;
        totals[count] = total;
        averages[count] = average;
        grades[count] = grade;
        
        count++;
        
        
        System.out.println("\nStudent added successfully!");
        System.out.println("Total:"+ total);
        System.out.println("Average:"+ average);
        System.out.println("Grade:"+ grade);
    }
    
    public static void viewStudents() {
          System.out.println("\n===== STUDENT LIST =====");
        int count;
        count = 0;
            if(count == 0) {

            System.out.println("No students added yet.");
            return;
                    
               for(int i = 0; i < count; i++) {
                      System.out.println("\nName: " + names[i]);

            System.out.println("Total: " + totals[i]);

            System.out.println("Average: " + averages[i]);

            System.out.println("Grade: " + grades[i]);
        }
    }
            
    /**
     *
     */
    public static void searchStudent() {

        // Ask user for name
      System.out.print("Enter student name to search: ");

        String searchName = input.nextLine();
        
        
        boolean found = false;
        
        for(int i = 0; i < count; i++) {

            
              if(names[i].equalsIgnoreCase(searchName)) {

                System.out.println("\nStudent Found!");

                System.out.println("Name: " + names[i]);

                System.out.println("Total: " + totals[i]);

                System.out.println("Average: " + averages[i]);

                System.out.println("Grade: " + grades[i]);

                // Student found
                found = true;
            }
        }
        
         if(found == false) {

            System.out.println("Student not found.");
        }
    }

 public static String calculateGrade(double avg) {

        /*
            If average is 80 or above,
            return A.
        */
        if(avg >= 80) {

            return "A";
        }

        // 70-79
        else if(avg >= 70) {

            return "B";
        }

        // 60-69
        else if(avg >= 60) {

            return "C";
        }

        // 50-59
        else if(avg >= 50) {

            return "D";
        }

        // Below 50
        else {

            return "E";
        }
    }

    private static void searchstudnt() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewstudent() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void addstudent() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

               
      
       
          

    
  


    
    

          
        
        
        
        
    
