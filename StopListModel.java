package bustracker;
import javax.swing.*;
import java.util.*;
//ListModel for Stops' List
public class StopListModel extends AbstractListModel<BusStop> {
    private ArrayList<BusStop> stopList;

    public StopListModel() {
        stopList = new ArrayList<BusStop>();
    }

    public int getSize() {
        return stopList.size();
    }

    public BusStop getElementAt(int index) {
        return stopList.get(index);
    }

    public void addElement(BusStop element) {
        if (findStopByName(element.getName()) == -1) {
            stopList.add(element);

            int index = stopList.size() - 1;
            fireIntervalAdded(this, index, index);
        }
    }

    public void removeElementAt(int index) {
        stopList.remove(index);
        fireIntervalRemoved(this, index, index);
    }

    public void clear() {
        int lastIndex = stopList.size() - 1;

        if (lastIndex >= 0) {
            stopList.clear();
            fireIntervalRemoved(this, 0, lastIndex);
        }
    }

    public int findStopByName(String name) {
        for (int i = 0; i < stopList.size(); i++) {
            if (stopList.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }
}