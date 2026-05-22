package za.ac.cput;

public class main {
    public static void main(String[] args){
        Employee employee = EmployeeFactory.createEmployee("FullTime", "Sabre", "sabre@gmail.com", "IT");
        System.out.println("Is the email valid: " + employee.isValidEmail());

        Employee employee2 = EmployeeFactory.createEmployee("PartTime", "John", "John@gmail.com", "IT");
        System.out.println("Is the email valid: " + employee2.isValidEmail());
    }
    }

