public class Route {
    private String stratPickUpAddress ;
    private String distantion ;
    private double tripPrice;

    public Route(String stratPickUpAddress, String distantion, double tripPrice) {
        this.stratPickUpAddress = stratPickUpAddress;
        this.distantion = distantion;
        this.tripPrice = tripPrice;
    }

    public Route() {
    }

    public String getStratPickUpAddress() {
        return stratPickUpAddress;
    }

    public void setStratPickUpAddress(String stratPickUpAddress) {
        this.stratPickUpAddress = stratPickUpAddress;
    }

    public String getDistantion() {
        return distantion;
    }

    public void setDistantion(String distantion) {
        this.distantion = distantion;
    }

    public double getTripPrice() {
        return tripPrice;
    }

    public void setTripPrice(int tripPrice) {
        this.tripPrice = tripPrice;
    }

    @Override
    public String toString() {
        return "Route{" +
                "stratPickUpAddress='" + stratPickUpAddress + '\'' +
                ", distantion='" + distantion + '\'' +
                ", tripPrice=" + tripPrice +
                '}';
    }
}
