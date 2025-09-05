import java.util.*;


public class car extends showroom implements utility {

   String car_name;
   String car_color;
   String car_fuel_type;
   int car_price;
   String car_transmission;




    @Override

    public void get_details()
    {
        System.out.println("car_name"+car_name);
        System.out.println("car_color"+car_color);
        System.out.println("car_fuel type"+car_fuel_type);
        System.out.println("car price"+car_price);
        System.out.println("car_transmission(auto or manual)"+car_transmission);
    }

    @Override
    public void set_details() {
        Scanner s=new Scanner(System.in);
        System.out.println("------------enter the car details-------------");
        System.out.println();
        System.out.println("enter the car name");
        car_name=s.nextLine();
        System.out.println("enter the car color");
        car_color=s.nextLine();
        System.out.println("enter the car fule type");
        car_fuel_type=s.nextLine();
        System.out.println("enter the car price");
        car_price=s.nextInt();
        System.out.println("enter the car transmission ");
        car_transmission=s.nextLine();
      total_car_in_stocks++;


    }
}
