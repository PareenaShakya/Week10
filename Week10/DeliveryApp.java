package Week10;



public class DeliveryApp 
{
    public static void main(String[] args) 
    {
        BikeDelivery bike = new BikeDelivery(101,"Tom",2000);
        CarDelivery car = new CarDelivery(102,"John",4000);
        System.out.println(bike);
        System.out.println("Bike Payment: " + bike.calculatePayment());
        System.out.println("Bike Payment (extra orders): " +bike.calculatePayment(5));
        System.out.println();
        System.out.println(car);
        System.out.println("Car Payment: " + car.calculatePayment());
        System.out.println("Car Payment (extra orders): " + car.calculatePayment(3));
    }
}
