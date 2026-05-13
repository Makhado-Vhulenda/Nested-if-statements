/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nested_statements;

/**
 *
 * @author makha
 */
import java.util.Scanner;

public class Nested_Statements {

    public static void main(String[] args) {
        Scanner marks = new Scanner (System.in);
        
        int passmark = 50;
        int distinction = 75;
        int supplementary = 40;
        
        System.out.println("Enter your test mark");
        int markz = marks.nextInt();
        
        if(markz >= passmark){
            
            if(markz >= distinction){
                System.out.println("You passed with a Distinction");
            }
            else{
                System.out.println("You passed");
            }
        }
        else if(markz < passmark){
            
            if(markz >= supplementary && markz < passmark){
                System.out.println("You failed and you qualify for a supplimentary");
            }
            else if(markz < supplementary){
                System.out.println("You failed");
            }
        }
    }
}
