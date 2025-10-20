/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salary;

/**
 *
 * @author Ari Tech
 */
public class salary {
    private String fname;
    private String lname;
    private double salary;

public salary(String fname,String lname,double salary){
this.fname=fname;
this.lname=lname;
this.salary=salary;




}
public String getfname(){
    return fname;
}
public String getlname(){
    return lname;


}
public double getsalary(){
    return salary;
}
public void display(){
    System.out.println("Name:"+fname+""+lname+"\t year salary:"+salary);
}
public void ysalary(double salary ){
  this.salary=salary*12;
}

public void rsalary(double salary){
this.salary=salary*1.1;


}
public void display1(){
    System.out.println("Name:"+fname+""+lname+"\t upgrade raise salary:"+salary);
}}
