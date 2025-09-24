// Блок 3. Введение в классы и объекты
// Задача 11 Создать класс Car с полями model и year. Добавь метод drive(), который выводит сообщение "Машина едет".

public class Car {
    private String model;
    private int year;
    public static void drive() {
        System.out.println("Машина едет");
    }
    public String getModel(){
        return model;
    }
    public int getYear(){
        return year;
    }
    public void setModel(String newModel){
        this.model = newModel;
    }
    public void setYear(int newYear){
        this.year = newYear;
    }
}
