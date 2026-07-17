package bustracker;

//Composite hierarchy leaf
public class BusStopLeaf extends RouteComponent {
    public BusStopLeaf(String name, int dwellMinutes) {
        super(name, dwellMinutes);
    }
    public int getTotalDwellMinutes() {
        return dwellMinutes;
    }

    public String getName() {
        return name;
    }
}