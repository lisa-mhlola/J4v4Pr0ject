/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.l0gin;

/**
 *
 * @author Student
 */
/*
 import java.util.Scanner;

public class Main{
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("===Registration===");
        */
        System.out.print("Enter first name:");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        /*
        System.out.print("Enter username(must contain _ and be max 5 characters): ");
        String userName = scanner.nextLine();
        
        System.out.print("Enter password(8= characters,capital, number, special character): ");
        String password =  scanner.nextLine();
        
        System.out.print("Enter cellphone number(eg +27123456789): ");
        String cellPhone =  scanner.nextLine();
        
        L0gin login = new L0gin(firstName, lastName, userName, password, cellPhone);
        
        System.out.println("\n" + login.registerUser());
        
        if (login.checkUserName() && login.checkPasswordComplexity() && login.checkCellPhoneNumber()){
           System.out.print("\n===Login===");
           
           System.out.print("Enter username: ");
           String enteredUserName = scanner.nextLine();
           
           System.out.print("Enter password: ");
           String enteredPassword = scanner.nextLine();
           
           System.out.print("\n" + login.returnLoginStatus(enteredUserName, enteredPassword));
        }
        
        scanner.close();
    }
}
