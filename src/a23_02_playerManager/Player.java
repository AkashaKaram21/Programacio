package a23_02_playerManager;

public class Player {
    private String name;
    private String surname;
    private byte age;
    private float height;
    private float weight;
    private int points;

    public Player(String name, String surname, byte age, float height, float weight, int points) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.points = points;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public byte getAge() {
        return age;
    }

    public float getHeight() {
        return height;
    }

    public float getWeight() {
        return weight;
    }

    public int getPoints() {
        return points;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    @Override
    public String toString() {
        return "Player [name=" + name + ", surname=" + surname + ", age=" + age + 
               ", height=" + height + ", weight=" + weight + ", points=" + points + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Player player = (Player) o;
        return age == player.age && Float.compare(height, player.height) == 0 && Float.compare(weight, player.weight) == 0 && points == player.points && name.equals(player.name) && surname.equals(player.surname);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + surname.hashCode();
        result = 31 * result + age;
        result = 31 * result + Float.hashCode(height);
        result = 31 * result + Float.hashCode(weight);
        result = 31 * result + points;
        return result;
    }
}