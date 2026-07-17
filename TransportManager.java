package bustracker;

public class TransportManager {
    private Assignable assignable;

    public TransportManager() {
        this.assignable = new BusAssignable();
    }

    public TransportManager(Assignable assignable) {
        this.assignable = assignable;
    }

    public void allocate(String driverName) {
        assignable.assignDriver(driverName);
    }
}