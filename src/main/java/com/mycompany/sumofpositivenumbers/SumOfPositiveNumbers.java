/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sumofpositivenumbers;

/**
 *
 * @author lab_services_student
 */
import java.util.Scanner;
public class SumOfPositiveNumbers {

    public static void main(String[] args) {
        
        Scanner input= new Scanner(System.in);
        int number;
        int sum = 0;
        
        while (true){
        
        System.out.print("Enter a posistive number (negative number to stop ):");
        number= input.nextInt();
        
        
        if(number <0 ){
        break;
        
        
        
        }
        
        sum =sum + number;
        
        }
      System.out.println("The sum of all positive numbers entered is : " + sum);
    }
}
