package bustracker;
import java.util.*;
//Composite stop group or hub
public class StopGroupComposite extends RouteComponent {
    private List<RouteComponent> children = new ArrayList<>();
    public StopGroupComposite(String name, int dwellMinutes) {
        super(name, dwellMinutes);
    }
    public void add(RouteComponent c) {
        children.add(c);
    }
    public void remove(RouteComponent c) {
        children.remove(c);
    }
    public int getTotalDwellMinutes() {
        int sum = dwellMinutes;
        for (RouteComponent c: children) {
            sum += c.getTotalDwellMinutes();
        }
        return sum;
    }
    public String toString() {
        return super.toString() + " "+ children;
    }
}
