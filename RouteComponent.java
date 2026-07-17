package bustracker;
//Base class composite hierarchy
abstract class RouteComponent {
    protected String name;
    protected int dwellMinutes;
    public RouteComponent(String name, int dwellMinutes) {
        this.name = name;
        this.dwellMinutes = dwellMinutes;
    }
    public String toString() {
        return name + "(" + dwellMinutes + "min)";
    }
    public String getName() {
        return name;
    }

    public abstract int getTotalDwellMinutes();
}