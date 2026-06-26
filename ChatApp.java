/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapp;
import java.util.Scanner;
/**
 *
 * @author lab_services_student
 */
public class ChatApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //registration process
        System.out.println("**********Registration Process*********");
         
        //Username
        System.out.print("Enter your username:");
        String Username = input.nextLine();
        
        if(checkUsername(Username)){
           System.out.println("Username successfully captured.");
        }else{
            System.out.println("Username is not correctly formatted.");
        }
        //cellphone number(+27)
        System.out.print("Enter your cellphone numbers:");
        String number = input.nextLine();
        
        if(checkCellPhoneNumber(number)){
            System.out.println("Cellphone number successfully captured.");
        }else{
            System.out.println("Cellphone number is not correctly formatted.");
        }
        //password
        System.out.print("Enter your password:");
        String password = input.nextLine();
        
        if(checkPassword(password)){
            System.out.println("Password successfully captured.");
        }else{
            System.out.println("Password is not correctly formatted.");
        }
    }
    //Constructors
    public static boolean checkUsername(String username){
        return username.contains("_") && username.length()<= 5;
    }
    public static boolean checkPassword(String password){
        if(password.length() < 8) return false;
        boolean hasCapital = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
        
        return hasCapital && hasNumber && hasSpecial;
    }
    public static boolean checkCellPhoneNumber(String number){
         if(number.matches("^\\+27\\d{9}$")){
             return true;
         }else{
             return false;
         }
    }
}
