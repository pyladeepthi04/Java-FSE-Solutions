import java.util.List;

record Person(String name, int age) {}

public class RecordDemo {
    public static void main(String[] args) {

        List<Person> people = List.of(
                new Person("John", 25),
                new Person("David", 18),
                new Person("Alice", 30)
        );

        people.forEach(System.out::println);

        System.out.println("Age > 20:");

        people.stream()
              .filter(p -> p.age() > 20)
              .forEach(System.out::println);
    }
}