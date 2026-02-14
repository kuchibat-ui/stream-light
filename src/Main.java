import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class Main {
    public static void main(String[] args) {
        List<Person> persons = Data.getPersons();


        List<Person> personList = persons.stream()
                .filter(person -> person.getAge() > 30)// фильтр на возраст больше 30
                .sorted()                     // в сравниваемом классе Person создан compareTo()
                                              // без него пришлось бы сравнивать с помощью существующего Comparator
                .collect(Collectors.toList());// создан новый List с новыми данными и записываается в personList

        personList.forEach(System.out::println); // выводится каждый элемент из списка personList




    }
}