public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        this.id = idGenerator++;
        this.name = "Unknown";
        this.age = 0;
    }

    public Person(String name, int age) {
        this.id = idGenerator++;
        this.name = isValidName(name) ? name.trim() : "Unknown";
        this.age = isValidAge(age) ? age : 0;
    }

    private boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }
    private boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }

    String formatSummary() {
        return "[ID #" + id + "] " + name + " (" + age + " y.o.)";
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name.trim();
        return true;
    }

    public int getAge() {
        return age;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }

    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}
