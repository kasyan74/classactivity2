/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package watchclass;
import java.util.Scanner;
/**
 *
 * @author Ari Tech
 */
public class watchclassmain {
    public static void main(String[] args) {
        int hour = 0;
        int minute=0;
        int second=0;
        
        Scanner input=new Scanner(System.in);
        watchclass watch1=new watchclass(1,2,3);
        watch1.display();
        System.out.println("do you want set time\n1.yes\n2.no");
       int an=input.nextInt();
        if(an==1){
            System.out.println("please enter the hour");
             hour=input.nextInt();watch1.sethour(hour);
            System.out.println("please enter the minute ");
             minute=input.nextInt();        watch1.setminute(minute);

            System.out.println("please enter the second");
                 second=input.nextInt();        watch1.setsecond(second);

            
        }
        if(an==2){
            input.close();
        }
             watchclass watch5=new watchclass(hour,minute,second); 
        
        System.out.println(hour+":"+minute+":"+second);
          watchclass watch2=new watchclass(12,20);
    watch2.display();
       watchclass watch3=new watchclass(0,20,1);
       watch3.display();
          watchclass watch4=new watchclass(0,0,1);
          watch4.display();
    }
 
}
