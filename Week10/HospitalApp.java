package Week10;



public class HospitalApp
{
    public static void main(String[] args) 
    {
    Doctor d1 = new Doctor(101, "Tom","Cardiologist", 15000);
    Nurse n1 = new Nurse(201, "Holly","Night", 5000);
    Nurse n2 = new Nurse(202, "Maya","Day", 4000);
    System.out.println(d1);
    System.out.println("Doctor Salary: " + d1.calculateSalary());
    System.out.println("Doctor Salary (with emergencies): " +d1.calculateSalary(3));
    System.out.println();
    System.out.println(n1);
    System.out.println("Nurse Salary: " + n1.calculateSalary());
    System.out.println();
    System.out.println(n2);
    System.out.println("Nurse Salary: " + n2.calculateSalary());
    
    }
}