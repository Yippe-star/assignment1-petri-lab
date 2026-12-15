public class Main {
    public static void main(String[] args) {

        Microbe bad = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + bad);


        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Dimashio", "E.coli", 90, 1.0));
        dish.add(new Microbe("Chungus", "E.coli", 10, 10.0));
        dish.add(new Microbe("Zhonel", "E.coli", 60, 0.5));
        dish.add(new Microbe("Bekaltyn", "Yeast", 70, 2.0));
        dish.add(new Microbe("Honeydina", "Yeast", 85, 1.5));

        dish.printReport();


        for (int t = 1; t <= 10; t++) {
            if (t <= 3) {
                dish.feedAll(10);
            }
            int born = dish.tick();
            System.out.println("Daughters added: " + born);
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Removed dead: " + removed);
        }


        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));
    }
}
