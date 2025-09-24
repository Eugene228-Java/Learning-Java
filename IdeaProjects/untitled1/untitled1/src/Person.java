// Задача 12 Создать класс Person с полями name и age. Добавь метод introduce(), который выводит "Привет, меня зовут ..." и возраст.

public class Person {
    public String name;
    public int age;
    public void introduce(){
        System.out.println("Привет, меня зовут " + name + ", " + "мне " + age);
    }
   public Person(String name, int age){
        this.name = name;
        this.age = age;
   }
}
