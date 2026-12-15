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
    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }
    public int countAlive(){
        int counter = 0;
        for (int i = 0; i < count; i++){
            if(slots[i].isAlive()){
                counter++;
            }
        }
        return counter;
    }
    public double averageEnergy(){
        int alive = 0;
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
                alive++;
            }
        }
        if(alive == 0){
            return 0.0;
        }
        else {
            return (double) sum / alive;
        }
    }

    public Microbe strongest(){
        Microbe best = null;
            for( int i = 0; i < count; i++){
                if (slots[i].isAlive() && (best == null || slots[i].getEnergy() > best.getEnergy())) {
                    best = slots[i];
                }
            }
            return best;
    }

    public int tick() {
        tickNumber++;

        int before = count;
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe d = slots[i].divide();
            if (d != null && add(d)) {
                added++;
            }
        }

        return added;
    }
    public int removeDead() {
        int w = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[w] = slots[i];
                w++;
            }
        }

        for (int i = w; i < count; i++) {
            slots[i] = null;
        }

        int removed = count - w;
        count = w;
        return removed;
    }
    public void printReport() {
        System.out.println("--- " + label + " | tick " + tickNumber
                + " | " + countAlive() + " alive / " + count + " in dish (capacity " + getCapacity() + ") ---");
        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    public String toString() {
        return label + ": " + count + "/" + getCapacity() + " microbes, "
                + countAlive() + " alive, avg energy "
                + String.format("%.1f", averageEnergy());
    }
}
