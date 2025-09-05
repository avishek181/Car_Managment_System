import java.util.*;
import java.util.UUID;

public class employee extends showroom implements utility {
    String emp_id;
    String emp_name;
    int emp_age;
    String emp_dept;
    @Override
    public void get_details()
    {
        System.out.println("employee id"+emp_id);
        System.out.println("employee name"+emp_name);
        System.out.println("employee age"+emp_age);
        System.out.println("employee department"+emp_dept);


    }
    @Override
    public void set_details()
    {
        Scanner s = new Scanner(System.in);
        UUID uuid = UUID.randomUUID();
        emp_id = String.valueOf(uuid);
        System.out.println("--------------enter employee details------------------");
        System.out.println();
        System.out.println("enter employee name");
        emp_name=s.nextLine();
        System.out.println("enter employee age");
        emp_age=s.nextInt();
        System.out.println("enter employee deptarment");
        emp_dept=s.nextLine();
    }
}
