public class NonSubscribersPassengers extends Passenger {

    private boolean discountCoupon;

    public NonSubscribersPassengers(String name, int id, Car reservesCar, double tripCost, boolean discountCoupon) {
        super(name, id, reservesCar, tripCost);
        this.discountCoupon = discountCoupon;
    }

    public NonSubscribersPassengers(String name, int id,boolean discountCoupon) {
        super(name, id, null, 0);
        this.discountCoupon = discountCoupon;
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }


    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    @Override
    public void reserveCar(Car car) throws Exception {

        if (car.getMaxCapcity() == 0) {
            throw new Exception("this car is fully booked (No Capacity)");
        }
        setReservesCar(car);
        double price = car.getFixedRoute().getTripPrice();
        // 10% --> 0.1
        if (discountCoupon) {
            this.setTripCost(price - (price * 0.1));

        } else {
            this.setTripCost(price);
        }
        car.setMaxCapcity(car.getMaxCapcity() - 1);
    }

    @Override
    public void displayInfo() {
        System.out.println("--------TRIP CONFIRMATION---------");
        System.out.println("Passenger Name: " + getName());
        System.out.println("Passenger Type: Non-SubScribe");
        System.out.println("Car code: " + getReservesCar().getCode());
        System.out.println("Route Details: ");
        System.out.println("The trip route will be from "+ getReservesCar().getFixedRoute().getStratPickUpAddress()
                + " to " + getReservesCar().getFixedRoute().getDistantion());

        System.out.println(discountCoupon ?
                "You have a 10% discount coupon 🎉 \nthe Route price was " +
                        getReservesCar().getFixedRoute().getTripPrice()+"SAR"
                + " \ntrip cost after discount " + getTripCost()+"SAR\n" +
                "Total cost: " + getTripCost()+"SAR" :
                "Route price: " + getReservesCar().getFixedRoute().getTripPrice()+"SAR | trip cost: " + getTripCost()+"SAR" );
        System.out.println("\n========================================\n");



    }
}



