/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.l0gin;

/**
 *
 * @author Student
 */
public class L0gin {

    private String userName;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    
public L0gin(String firstName, String lastName, String userName, String password, String cellPhoneNumber) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.userName = userName;
    this.password = password;
    this.cellPhoneNumber = cellPhoneNumber;
}

public boolean checkUserName(){
    return userName.contains("_") && userName.length() <=5;
}

public boolean checkPasswordComplexity(){
    if (password.length()<8) return false;
    
    boolean hasCapital = false;
    boolean hasNumber = false;
    boolean hasSpecial = false;
    
    for (char c: password.toCharArray()){
        if(Character.isUpperCase(c)) hasCapital = true;
        if(Character.isDigit(c)) hasNumber = true;
        if(Character.isLetterOrDigit(c)) hasSpecial = true;
    }
    
    return hasCapital && hasNumber && hasSpecial;
}

public boolean checkCellPhoneNumber(){
    return cellPhoneNumber.matches("\\+27\\d{9}");
}

public String registerUser(){
    if(!checkUserName()){
        return "Username is not correctly formatted; please ensure that your username " + "contains an underscore and is no more than five characters in length.";
    }
    if (!checkPasswordComplexity()){
        return "Password is not correctly formatted; please ensure that the password " + "contains at least eight characters, a capital letter, a number, and a special character.";
    }
    if (!checkCellPhoneNumber()){
        return "Cell number is incorrectly formatted or does not contain an international code;" + "please correct the number and try again.";
    }
    return """
           Username successfully captured.
           Password successfully captured.
           Cell number successfully captured,""";
}

public boolean loginUser(String enteredUserName, String enteredPassword){
    return this.userName.equals(enteredUserName) && this.password.equals(enteredPassword);
}

public String returnLoginStatus(String enteredUserName, String enteredPassword){
    if (loginUser(enteredUserName, enteredPassword)) {
        return "Welcome " +firstName +lastName + ", it is great to see you again.";
    }
    else{
        return "Username or password incorrect, please try again.";
    }
}
}