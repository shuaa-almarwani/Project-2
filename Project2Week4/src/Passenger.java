 abstract class Passenger {

    private String name ;
    private int id ;
    private Car reservesCar ;
    private double tripCost ;

     public Passenger(String name, int id, Car reservesCar, double tripCost) {
         this.name = name;
         this.id = id;
         this.reservesCar = reservesCar;
         this.tripCost = tripCost;
     }

     public Passenger() {
     }

     public String getName() {
         return name;
     }

     public void setName(String name) {
         this.name = name;
     }

     public Car getReservesCar() {
         return reservesCar;
     }

     public void setReservesCar(Car reservesCar) {
         this.reservesCar = reservesCar;
     }

     public int getId() {
         return id;
     }

     public void setId(int id) {
         this.id = id;
     }

     public double getTripCost() {
         return tripCost;
     }

     public void setTripCost(double tripCost) {
         this.tripCost = tripCost;
     }
     public abstract void reserveCar(Car car) throws Exception;
     public abstract void displayInfo();

     @Override
     public String toString() {
         return "Passenger{" +
                 "name='" + name + '\'' +
                 ", id=" + id +
                 ", reservesCar=" + reservesCar +
                 ", tripCost=" + tripCost +
                 '}';
     }
 }
