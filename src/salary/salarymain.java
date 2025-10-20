/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salary;

/**
 *
 * @author Ari Tech
 */
public class salarymain {
    public static void main(String[] args) {
        salary input=new salary("kasyan","sardar",800);
        input.display();
        input.ysalary(800);
        input.display();
        System.out.println("10 precent salary raised");
      salary input1=new salary("kasyan","sardar",800);
        input1.rsalary(800);
     
        input1.display1();
    }
}
