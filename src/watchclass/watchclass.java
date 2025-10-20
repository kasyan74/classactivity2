/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package watchclass;

/**
 *
 * @author Ari Tech
 */
public class watchclass {
 private int hour;
 private int minute;
 private int second;
    public watchclass(int hour,int minute,int second){
   
   this.hour=hour;
   this.minute=minute;
   this.second=second;
           
        
}   public watchclass(int hour,int minute){
   this.hour=hour;
   this.minute=minute;
   
}public watchclass(int hour){
 this.hour=hour;
 
}
public watchclass(){
   
}
public void sethour(int Hour){
    hour=Hour;
    
} 
public void setminute(int Minute){
   minute=Minute; 
}
public void setsecond(int Second){
        second=Second;}
public int getminute(){
    return minute;
}
public int gethour(){
    return hour;
}
public int getsecond(){
    return second;
}
public void display(){
    System.out.println(""+gethour()+":"+getminute()+":"+getsecond());
    
}
}
