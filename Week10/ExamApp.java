package Week10;


public class ExamApp 
{
    public static void main(String[] args) 
    {
        ScienceStudent s1 = new ScienceStudent(1, "Tom", 48);
        ManagementStudent m1 = new ManagementStudent(2, "John", 42);
        System.out.println(s1);
        System.out.println("Result: " + s1.calculateResult());
        System.out.println("Result with Grace: " +s1.calculateResult(5));
        System.out.println();
        System.out.println(m1);
        System.out.println("Result: " + m1.calculateResult());
        System.out.println("Result with Grace: " +m1.calculateResult(4));
    }
}