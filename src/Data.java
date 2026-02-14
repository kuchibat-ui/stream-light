import java.util.ArrayList;
import java.util.List;

public class Data {

    private static List<Person> persons = new ArrayList<>();

    public static List<Person> getPersons() {
        return persons;
    }

    static {
       Person person1 = new Person("Ivan","Petrov",36);
        Person person2 = new Person("Petya","Sidorov",30);
        Person person3 = new Person("Vasyf","Suvorov",25);
        Person person4 = new Person("Grisha","Gukov",26);
        Person person5 = new Person("nadya","Putin",45);
        Person person6 = new Person("Valera","nidov",26);
        Person person7 = new Person("Sveta","Kokov",46);
        Person person8 = new Person("Gilyana","sustrov",16);
        Person person9 = new Person("Natasha","poprov",20);
        Person person10 = new Person("Ivan","Petrov",26);

        persons.add(person1);
        persons.add(person2);
        persons.add(person3);
        persons.add(person4);
        persons.add(person5);
        persons.add(person6);
        persons.add(person7);
        persons.add(person8);
        persons.add(person9);
        persons.add(person10);


    }
}
