//Задачи на коллекции и копирующие конструкторы

//3. Класс Car

//Создай класс Car с полями brand, model, year.
//Сделай конструктор с параметрами и копирующий конструктор.
//Добавь 3 машины в список ArrayList<Car>.

public class Car1 {
    public String brand;
    public String model;
    public int year;

    Car1(String brand, String model, int year){
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    Car1(Car1 copy_of_car){
        this.brand = copy_of_car.brand;
        this.model = copy_of_car.model;
        this.year = copy_of_car.year;
    }

    @Override
    public String toString(){
        return brand + " " + model + " " + year;
    }
}
