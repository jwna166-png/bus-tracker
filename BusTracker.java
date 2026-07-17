package bustracker;
import java.util.*;
//Observable bus tracker

class BusTracker extends Observable {
    private Bus bus;
    public BusTracker(Bus bus) {
        this.bus = bus;
    }
    public Bus getBus() {
        return bus;
    }
    public void notifyArrival(RouteComponent stop, int etaMinutes) {
        String message = bus.getBusNumber() + " arriving at " + stop + " in " + etaMinutes + " mins";
        setChanged();
        notifyObservers(message);
    }

}