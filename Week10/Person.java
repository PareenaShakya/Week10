package Week10;



public class Person
{
    private int id;
    private String name;
    
    
    public Person(int id, String name) 
    {
        this.id = id;
        this.name = name;
    }
    
    public void setId(int id)
    {
        this.id=id;
    }
    
    public int getId()
    {
        return this.id;
    }
    
    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }
    
    @Override
    public String toString() 
    {
        return "ID: " + this.id + ", Name: " + this.name;
    }
    
    public double calculateSalary()
    {
        return 800000.0;
    }
}