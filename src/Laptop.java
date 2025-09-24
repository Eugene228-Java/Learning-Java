//Задачи на компаратор (Comparator)

//25. Создать класс Laptop с полями brand, ram, price.
//Сортировать по цене, затем по RAM.

public class Laptop {
   public String brand;
   public int ram;
   public double price;

   public Laptop(String brand, int ram, double price){
       this.brand = brand;
       this.ram = ram;
       this.price = price;
   }

   public String toString(){
    return brand + " " + ram + " " + price;
   }
}