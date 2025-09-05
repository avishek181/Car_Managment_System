import java.sql.SQLOutput;
import java.util.*;

public class showroom implements utility {
    String showroom_name;
    String address;
    int total_employee;
    int total_car_in_stocks=0;
    String manager_name;
@Override
    public void get_details()
    {
        System.out.println("showroom_name"+showroom_name);
        System.out.println("showroom_address"+address);
        System.out.println("manager name"+manager_name);

        System.out.println("total_employee"+total_employee);
        System.out.println("total car_in_stock"+total_car_in_stocks);
        System.out.println();
        System.out.println();
    }
    @Override
    public void set_details()
    {
        Scanner s=new Scanner (System.in);
        System.out.println("--------------enter the showroom Details-------------------------");
        System.out.println();
        System.out.println("enter showroom name");
        showroom_name=s.nextLine();
        System.out.println("enter address");
        address=s.nextLine();
        System.out.println("enter manager name");
        manager_name=s.nextLine();
        System.out.println("enter total employee");
        total_employee=s.nextInt();
        System.out.println("enter car in stock");
       total_car_in_stocks=s.nextInt();

    }
}
