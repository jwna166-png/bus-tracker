package bustracker;

import java.util.*;

public class Bus {
    private String busNumber = "500";
    private Driver driver;

    // Add this: store all stops for this bus
    private List<BusStop> stops = new ArrayList<>();

    public Bus(String n, Driver driver) {
        this.busNumber = n;

        if (driver.getBuses().size() >= 3) {
            throw new IllegalArgumentException("Cannot assign more than 3 buses.");
        }

        assignDriver(driver);
    }

    public String getBusNumber() {
        return busNumber;
    }

    public Driver getDriver() {
        return driver;
    }

    // Add this method
    public void addStop(BusStop stop) {
        stops.add(stop);
    }

    // Add this method
    public List<BusStop> getStops() {
        return stops;
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
        driver.allocate(this);
    }

    public String toString() {
        return busNumber + " (" + driver.getName() + ")";
    }
}