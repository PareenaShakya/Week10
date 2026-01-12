package Week10;



public class BikeDelivery extends DeliveryPartner
{
    private double fuelAllowance;

    public BikeDelivery(int partnerId, String name,double fuelAllowance) 
    {
        super(partnerId, name);
        this.fuelAllowance = fuelAllowance;
    }

    @Override
    public double calculatePayment()
    {
        return super.calculatePayment() + fuelAllowance;
    }

    public double calculatePayment(int extraOrders) 
    {
        return calculatePayment() + (extraOrders * 100);
    }

    @Override
    public String toString() 
    {
        return super.toString() +", Fuel Allowance: " + fuelAllowance;
    }
}