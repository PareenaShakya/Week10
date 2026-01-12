package Week10;



public class DeliveryPartner
{
    private int partnerId;
    private String name;
    public DeliveryPartner(int partnerId, String name) 
    {
        this.partnerId = partnerId;
        this.name = name;
    }

    public int getPartnerId() 
    {
        return partnerId;
    }

    public void setPartnerId(int partnerId) 
    {
        this.partnerId = partnerId;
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
        return "Partner ID: " + partnerId +", Name: " + name;
    }
    
    public double calculatePayment()
    {
        return 700000.0;
    }
}