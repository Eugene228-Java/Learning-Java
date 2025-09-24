//Пример как использовать список в качестве параметра

import java.util.ArrayList;

public class Person1 {
    String name;
    int age;
    ArrayList<String> hobbies;

    public Person1(String name, int age, ArrayList<String> hobbies) {
        this.name = name;
        this.age = age;
        this.hobbies = new ArrayList<>(hobbies);
    }

    public void addHobby (String hobby){
        this.hobbies.add(hobby);
    }

    @Override
    public String toString () {
        return name + "(" + age + ") " + hobbies;
    }

}
