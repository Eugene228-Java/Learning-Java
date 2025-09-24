//Задачи на коллекции и копирующие конструкторы

//4. Класс Person

//Создай класс Person3 с полями name и hobbies (ArrayList<String>).
//Сделай конструктор с параметрами и копирующий конструктор (глубокая копия списка).
//Проверь, что изменения списка у копии не влияют на оригинал.

import java.util.*;

public class Person3 {
   public String name;
   public ArrayList<String> hobbies;

    public Person3(String name, ArrayList<String> hobbies){
        this.name = name;
        this.hobbies = new ArrayList<>(hobbies);
    }

    Person3(Person3 copy_of_person){
        this.name = copy_of_person.name;
        this.hobbies = new ArrayList<>(copy_of_person.hobbies);
    }

    public void addHobby(String hobby){
        this.hobbies.add(hobby);
    }

    @Override
    public String toString(){
        return name + " " + hobbies;
    }
}