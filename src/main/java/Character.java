public class Character extends Entity {

    private String name;

    public Character(int x, int y, int speed, String spriteLocation, String name) {
        super(x, y, speed, spriteLocation);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
