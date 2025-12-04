public class Animal {
    String  name;
    int maxRunDistance;
    int maxSwimDistance;

    static int animalsCount = 0;


    public Animal(String name) {
        this.name = name;
        animalsCount++;

    }

    public void run(int distance) {
        if (distance <= maxRunDistance) {
            System.out.println(name + "пробежал: " + distance + "м.");
        } else {
            System.out.println(name + "не пробежал" + distance + "м.");
        }
    }
    public void swim(int distance) {
        if (maxSwimDistance == 0) {
            System.out.println(name + "не умеет плавать");
        }else if (distance <= maxSwimDistance) {
            System.out.println(name + "проплыл" + distance + "метров");
        } else System.out.println(name + "не смог проплыть " + distance + "метров");
    }
}
