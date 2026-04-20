//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    Route route1 = new Route("home","work",110);
    Route route2 = new Route("work","home",120);
    Car car1 = new Car(111,route1,1);
    Car car2 = new Car(222,route2,0);

    Passenger[] passengers = new Passenger[2];
    passengers[0] = new SubscribersPassenger("SHUAA",112);
    passengers[1] =new NonSubscribersPassengers("SARA", 11,true);

    for (int i = 0; i < passengers.length; i++) {
        try {
            if (i == 0) {
                passengers[i].reserveCar(car1);
            } else {
                passengers[i].reserveCar(car2);
            }
            passengers[i].displayInfo();

        } catch (Exception e) {
            System.out.println("Error while booking the trip " + passengers[i].getName() + ": " + e.getMessage());
            System.out.println("--------------------");
        }
    }
}
