package MiniGame;

import java.util.ArrayList;

class Inventory implements Cloneable {
    private ArrayList<String> items;

    public Inventory() { items = new ArrayList<>(); }

    public void addItem(String item) { items.add(item); }
    public void removeItem(String item) { items.remove(item); }
    public ArrayList<String> getItems() { return items; }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}


