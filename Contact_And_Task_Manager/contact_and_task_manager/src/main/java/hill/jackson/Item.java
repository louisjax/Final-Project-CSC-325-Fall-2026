package hill.jackson;

import java.util.ArrayList;

public class Item implements listManager {
    ArrayList<Item> items = new ArrayList<>();
    ArrayList<Contact> contacts = new ArrayList<>();
    ArrayList<Task> tasks = new ArrayList<>();
    
    @Override
    public void addItem(Item i) {
        items.add(i);
    }

    public void addContact(Contact c) {
        contacts.add(c);
    }

    public void addTask(Task t) {
        tasks.add(t);
    }

    @Override
    public void removeItem(int index) {
        try {
            items.remove(index);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeContact(int index) {
        try {
            contacts.remove(index);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeTask(int index) {
        try {
            tasks.remove(index);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<Item> getAllItems() {
        return items;
    }

    public Contact getContacts() {
        for (Contact c : this.contacts) {
            return c;
        }
        return null;
    }

    public Task getTasks() {
        for (Task t : this.tasks) {
            return t;
        }
        return null;
    }

    public Integer getTotalTasks() {
        int count = this.tasks.size();
        return count;
    }

    public Integer getCompletedTasks() {
        int count = 0;
        for (Task t : this.tasks) {
            if(t.getBoolean() == true) {
                count += 1;
            }
        }
        return count;
    }

    public Integer getRemainingTasks() {
        int count = 0;
        for(Task t : tasks) {
            if(t.getBoolean() == false) {
                count += 1;
            }
        }
        return count;
    }
}
