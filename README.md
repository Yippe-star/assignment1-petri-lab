# Petri Lab: Grow Your First Colony

## 1. What the program does
This program simulates a digital petri dish colony using two main classes: `Microbe` and `PetriDish`. A `Microbe` represents an individual organism with a species, label, energy level, and generation count, and it can feed to gain energy or divide into a new generation when it has enough energy. A `PetriDish` manages a collection of microbes and advances the simulation step-by-step. During a single `tick()`, the dish feeds the microbes and triggers division for those that meet the energy threshold. To keep the simulation state consistent, invalid inputs (such as blank labels or negative energy values) are automatically replaced with safe defaults or rejected.

## 2. How to compile and run
    javac -d out src/*.java
    java -cp out Main
    java -cp out PetriTests

## 3. Screenshots
![Main start](docs/screenshots/main-start.jpg)
![Main end](docs/screenshots/main-end.jpg)
![Tests](docs/screenshots/tests.jpg)

## 4. Questions
**Why is there no setter for species, energy and generation?**
* **Species:** `species` is marked `final` because an organism's biological species is permanent and cannot change during its lifetime.
* **Energy:** `energy` should only be modified through controlled internal actions like `feed()` or `divide()` rather than arbitrary external setters, which prevents outside code from setting invalid or negative energy values.
* **Generation:** `generation` only increments when a microbe divides; `divide()` controls this value so new offspring accurately reflect their lineage rather than being manually altered.

**Why does tick() save `before`?**
During `tick()`, looping through the microbes and calling `divide()` adds newly created daughter microbes to the dish, increasing `count`. Saving `int before = count;` before the loop ensures that only the microbes that existed at the start of the tick are processed—if the loop checked `count` dynamically, newly divided microbes would immediately divide again within the same tick, causing an infinite loop or exponential overgrowth.

**A bug I met and how I fixed it**
I initially checked for empty labels using `label == ""` instead of `label.isBlank()`. In Java, `==` compares object references rather than string contents, and it also failed to catch whitespace-only strings like `"   "`. I fixed this by replacing the check with `label == null || label.isBlank()` so that missing or whitespace-only labels are properly caught and replaced with a default name.

## 5. AI use
I only used AI for code review and to help fix bugs.
