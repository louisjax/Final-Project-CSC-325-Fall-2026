package hill.jackson;

import java.util.ArrayList;

public interface listManager {
    void addItem(Item i);
    void removeItem(int index);
    ArrayList<Item> getAllItems();
}