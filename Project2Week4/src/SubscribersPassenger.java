public class SubscribersPassenger extends Passenger{


    public SubscribersPassenger(String name, int id, Car reservesCar, double tripCost) {
        super(name, id, reservesCar, tripCost);

    }

    public SubscribersPassenger(String name, int id) {
        super(name, id, null, 0);
    }



    @Override
    public void reserveCar(Car car) throws Exception {
        if (car.getMaxCapcity() == 0) {
            throw new Exception("this car is fully booked (No Capacity)");
        }
        setReservesCar(car);
       setTripCost(car.getFixedRoute().getTripPrice() / 2);
        car.setMaxCapcity(car.getMaxCapcity() - 1);
    }
    @Override
    public void displayInfo() {
        System.out.println("--------TRIP CONFIRMATION---------");
        System.out.println("Passenger Name: " + getName());
        System.out.println("Passenger Type: Subscriber");
        System.out.println("Car Number: " + getReservesCar().getCode());
        System.out.println("Route Details: ");
                System.out.println("The trip route will be from "+ getReservesCar().getFixedRoute().getStratPickUpAddress()
                + " to " + getReservesCar().getFixedRoute().getDistantion());
        System.out.println(
                "You have a 50% discount coupon 🎉 \nthe Route price was " +
                getReservesCar().getFixedRoute().getTripPrice()+"SAR"
                + " \ntrip cost after discount " + getTripCost()+"SAR\n" +
                "Total cost: " + getTripCost()+"SAR" );
        System.out.println("\n========================================\n");
    }





}


