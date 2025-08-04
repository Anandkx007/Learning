package Chapter1.Polymorphism;

public class Main {

    public static void main(String[] args) {
        CompileTimePolymorphism compileTimePolymorphism = new CompileTimePolymorphism();
        compileTimePolymorphism.add(1, 2);
        System.out.println(compileTimePolymorphism.add(1));

        // Runtime polymorphism

        Cat cat = new Cat();
        cat.sound();
        Dog dog = new Dog();
        dog.sound();
    }
}
