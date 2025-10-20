/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentclass;

/**
 *
 * @author Ari Tech
 */
public class stuclass {
    private String name;
 private int Id;
 private final String dep;
 private String semster;
 
 public stuclass(String student,int id,String dep,String semster){
     this.name=student;
     this.Id=id;
     this.dep=dep;
     this.semster=semster;
 }
 public String getstudent(){
     return name;
 }
 public int getid(){
     return Id;
 }
  public String getdep(){
     return dep;
}  public String getsem(){
     return semster;
}
public void display(){
    System.out.println("iD:"+Id);
    System.out.println("name:"+name);
    System.out.println("dep:"+dep);
    System.out.println("semster:"+semster);
}}
