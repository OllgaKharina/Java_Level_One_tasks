package Task_3;

public class Wall {
    private int height;

    public  Wall(int height) {
        this.height = height;
    }

    public void pass(Participant participant) {
        participant.jump(height);
    }
}


