// Задача 16 Сделать массив объектов Animals (собаки, кошки) и вызови у всех метод sound() (полиморфизм).

public class Animals {
    private String name;
    public String getName(){
        return name;
    }
    public void setName(String newName){
        this.name = newName;
    }
    public void sound(){
        System.out.println("Animal sound");
    }
}