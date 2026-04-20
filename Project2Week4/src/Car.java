public class Car {
    private int code;
    private Route fixedRoute ;
    private int maxCapcity;

    public Car(int code, Route fixedRoute, int maxCapcity) {
        this.code = code;
        this.fixedRoute = fixedRoute;
        this.maxCapcity = maxCapcity;
    }

    public Route getFixedRoute() {
        return fixedRoute;
    }

    public void setFixedRoute(Route fixedRoute) {
        this.fixedRoute = fixedRoute;
    }

    public Car() {
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
    public int getMaxCapcity() {
        return maxCapcity;
    }
    public void setMaxCapcity(int maxCapcity) {
        this.maxCapcity = maxCapcity;
    }
    @Override
    public String toString() {
        return "Car{" +
                "code=" + code +
                ", fixedRoute=" + fixedRoute +
                ", maxCapcity=" + maxCapcity +
                '}';
    }
}
