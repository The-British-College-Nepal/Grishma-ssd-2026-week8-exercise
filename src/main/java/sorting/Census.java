
package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of Person instances.
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    // Adds a person, ignoring null values
    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    // Removes a person and returns true or false
    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    // Returns an unmodifiable view of people
    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    // Returns total number of people
    public int countPeople() {
        return people.size();
    }

    // Counts male people
    public int countMales() {
        int count = 0;

        for (Person person : people) {
            if (person.isMale()) {
                count++;
            }
        }

        return count;
    }

    // Counts female people
    public int countFemales() {
        return countPeople() - countMales();
    }

    // Sorts people by age in ascending order
    public void sortOnAge() {
        Collections.sort(people, Comparator.comparingInt(Person::getAge));
    }

    // Sorts people by height in ascending order using lambda
    public void sortOnHeight() {
        people.sort((p1, p2) ->
                Integer.compare(p1.getHeight(), p2.getHeight()));
    }

    // Sorts females before males
    public void sortOnGender() {
        people.sort((p1, p2) ->
                Boolean.compare(p1.isMale(), p2.isMale()));
    }

    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();

        buffer.append("People in census\n----------------\n");

        for (Person person : people) {
            buffer.append(person).append("\n");
        }

        buffer.append("----------------\n");

        return buffer.toString();
    }
}
