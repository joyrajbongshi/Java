public class EmployeeMain {

    public static void main(String[] args) {

        Employee employee = new Employee();
        employee.firstName = "Joy";
        employee.lastName = "Rajbongshi";
        employee.age = 20;
        employee.gender = 'M';

        System.out.println(employee.getAge());
        System.out.println(employee.getGender());



    }




}
