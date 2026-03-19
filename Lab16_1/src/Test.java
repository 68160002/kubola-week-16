public class Test {

    public static void main(String[] args) {
        Dog d = new Dog();
        d.setName("Pepsi");
        d.setWeight(3.5);

        Cat c = new Cat();
        c.setName("Kitty");
        c.setWeight(1);

        Dog d1 = new Dog("Fanta",2);
        Cat c1 = new Cat("Peud",2);
        Pet p = new Pet("Bubu",5);
        Pet p1 = new Cat("Jiji",3);

        p1 = new Dog("Coco",4);

        System.out.println(d.makeNoise());
        System.out.println(c.makeNoise());
        System.out.println(d1.makeNoise());
        System.out.println(c1.makeNoise());
        System.out.println(p.makeNoise());
        System.out.println(p1.makeNoise());
    }
}
