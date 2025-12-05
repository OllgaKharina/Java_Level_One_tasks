package Task_3;

public class CatTask3 implements Participant {
    private String name;
    private int maxLength;
    private int maxHeight;
    private boolean isАctive = true;

    public CatTask3(String name, int maxLength, int  maxHeight) {
        this.name = name;
        this.maxLength = maxLength;
        this.maxHeight =  maxHeight;
    }
    public void run(int distance) {
        if (distance <=  maxLength) {
            System.out.println(name + " пробежал " + distance + " м");
        } else {
            System.out.println(name + " НЕ смог пробежать " + distance + " м");
            isАctive = false;
        }
    }

    public void jump(int  height) {
        if ( height < maxHeight) {
            System.out.println(name + " прыгнул" + height + " м");
        } else {
            System.out.println(name +   "не смог прыгнуть");
            isАctive = false;
        }
    }

    public boolean isActive() {
        return isАctive;
    }
}
