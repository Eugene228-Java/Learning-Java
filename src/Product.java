//Задачи на компаратор (Comparator)

//23. Создать класс Product с полями name, price.
//Сортировать по цене (возрастание).

public class Product {
public String name;
public double price;

public Product(String name, double price){
    this.name = name;
    this.price = price;
}

public String toString(){
    return name + " " + price;
   }
}