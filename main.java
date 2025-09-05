import java.sql.SQLOutput;
import java.util.*;
import java.lang.*;
interface utility{
    public void get_details();
    public void set_details();
}
public class main {
    static void main_menu()
    {
        System.out.println("----------WELCOME TO THE SHOWROOM MANAGMENT SYSTEM");
        System.out.println();
        System.out.println("-------ENTER YOUR CHOICE------------");
        System.out.println();
        System.out.println("1. Add showroom\t\t\t\t 2. Add Employee\t\t\t\t 3. Add Cars");
        System.out.println();
        System.out.println("4. Get showroom\t\t\t\t 5. Get Employee\t\t\t\t 6. Get Cars");
        System.out.println();
        System.out.println("----------ENTER 0 TO EXIST IT");

    }
    public static void main(String args[])
    {
        Scanner s=new Scanner (System.in);
        showroom showroomm[]=new showroom[5];
        employee employees[]= new employee[5];
        car cars[]=new car[5];
        int car_counter=0;
        int showroom_counter=0;
        int employee_counter=0;
        int cars_counter=0;
        int choice=100;
        while(choice!=0)
        {
            main_menu();
            choice=s.nextInt();
            while(choice!=9&& choice!=0){
                switch(choice) {


                    case 1:
                        showroomm[showroom_counter] = new showroom();
                        showroomm[showroom_counter].set_details();
                        showroom_counter++;
                        System.out.println();
                        System.out.println("1. Add showroom");
                        System.out.println("9. go to main menu");
                        choice = s.nextInt();
                        break;
                    case 2:
                        employees[employee_counter] = new employee();
                        employees[employee_counter].set_details();
                        employee_counter++;
                        System.out.println();
                        System.out.println("1. Add Employee");
                        System.out.println("9. go to main menu");
                        choice = s.nextInt();
                        break;
                    case 3:
                        cars[cars_counter]=new car();
                        cars[cars_counter].set_details();
                        cars_counter++;
                        System.out.println();
                        System.out.println("1. Add cars");
                        System.out.println("9. go to main menu");
                        choice=s.nextInt();
                        break;
                    case 4:
                      for(int i=0;i<showroom_counter;i++) {
                          showroomm[i].get_details();
                          System.out.println();
                          System.out.println();
                      }
                        System.out.println();
                        System.out.println("go back to the main menu");
                          System.out.println(" 0] exit");
                          choice =s.nextInt();
                          break;
                    case 5:
                        for(int i=0;i<employee_counter;i++) {
                            employees[i].get_details();
                            System.out.println();
                            System.out.println();
                        }
                        System.out.println();
                        System.out.println("go back to the main menu");
                        System.out.println(" 0] exit");
                        choice =s.nextInt();
                        break;
                    case 6:
                        for(int i=0;i<cars_counter;i++) {
                            cars[i].get_details();
                            System.out.println();
                            System.out.println();
                        }
                        System.out.println("go back to the main menu");
                        System.out.println(" 0] exit");
                        choice =s.nextInt();
                        break;
                    default:
                        System.out.println("enter your valid choice");
                        break;




                }
            }
        }

    }
}
