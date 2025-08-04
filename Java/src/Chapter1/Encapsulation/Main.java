package Chapter1.Encapsulation;

public class Main {

    public static void main(String[] args) {
        Person person = new Person();
        person.setAge(10);
        person.setName("Anand");
        System.out.println(person.getAge());
        System.out.println(person.getName());
    }
}
