public class PetriDish {
    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity >= 1 && capacity <= 100 ) {
            this.slots = new Microbe[capacity];
        } else {
            this.slots = new Microbe[10];
        }

        this.count = 0;
        this.tickNumber = 0;
    }
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;
    public int getCapacity() { return slots.length; }
    public String getLabel() { return label; }
    public int getCount() {return count; }

    public int getTickNumber() {return tickNumber; }

    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {   // nothing to add, or the dish is full
            return false;
        }
        slots[count] = m;   // put it in the first empty box
        count++;            // one more microbe
        return true;
    }
    public Microbe get(int index){
        if(index >= 0 && index < count){
            return slots[index];
        }
        else{
            return null;
        }
    }
}
