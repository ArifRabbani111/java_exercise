public class PP05_Dog {
    private String name;
    private int age;
    private String breed;

    public PP05_Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    public void bark() { System.out.println(name + " says: Woof woof!"); }
    public void spin() { System.out.println(name + " spins around."); }
    public void run() { System.out.println(name + " runs fast!"); }

    public static void main(String[] args) {
        PP05_Dog d = new PP05_Dog("Tommy", 3, "Labrador");
        d.bark();
        d.spin();
        d.run();
    }
}