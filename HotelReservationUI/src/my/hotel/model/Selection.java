package my.hotel.model;

public class Selection {

  
    private static Selection instance;
    private int selected;

    private Selection() {
        selected = 0;
    }

    public static Selection getInstance() {
        if (instance == null) {
            instance = new Selection();
        }
        return instance;
    }

    public int getSelected() {
        return selected;
    }

    public void setSelected(int selected) {
        this.selected = selected;
    }
}