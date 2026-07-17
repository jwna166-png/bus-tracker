package bustracker;

// Adapter to Adaptee BusStopLeaf for JList
public class BusStop extends RouteComponent {
    private BusStopLeaf adaptee;
    private String location;
    private boolean major;

    public BusStop(String name, String location, boolean major) {
        super(name, 0);
        this.adaptee = new BusStopLeaf(name, 0);
        this.location = location;
        this.major = major;
    }

    public BusStop(BusStopLeaf adaptee) {
        super(adaptee.getName(), adaptee.getTotalDwellMinutes());
        this.adaptee = adaptee;
        this.location = "";
        this.major = false;
    }

    @Override
    public String getName() {
        return adaptee.getName();
    }

    public BusStopLeaf getLeaf() {
        return adaptee;
    }

    @Override
    public int getTotalDwellMinutes() {
        return adaptee.getTotalDwellMinutes();
    }

    @Override
    public String toString() {
        if (major) {
            return "Major Stop: '" + adaptee.getName() + "' (Location: " + location + ")";
        } else {
            return "Stop: '" + adaptee.getName() + "' (Location: " + location + ")";
        }
    }
}