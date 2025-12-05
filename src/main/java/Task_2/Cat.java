package Task_2;

public class Cat extends Animal {
    public static int catsCount;

    public Cat(String name) {
        super(name);
        this.maxRunDistance = 200;
        this.maxSwimDistance = 0;
        catsCount++;
    }
}
