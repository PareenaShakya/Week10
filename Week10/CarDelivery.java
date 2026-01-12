package Week10;



public class CarDelivery extends DeliveryPartner
{
    private double maintenanceAllowance;
    public CarDelivery(int partnerId,String name,double maintenanceAllowance) 
    {
        super(partnerId, name);
        this.maintenanceAllowance=maintenanceAllowance;
    }

    @Override
    public double calculatePayment() 
    {
        return super.calculatePayment()+maintenanceAllowance;
    }

    public double calculatePayment(int extraOrders) 
    {
        return calculatePayment()+(extraOrders*150);
    }

    @Override
    public String toString() 
    {
        return super.toString() +", Maintenance Allowance: " + maintenanceAllowance;
    }
}




