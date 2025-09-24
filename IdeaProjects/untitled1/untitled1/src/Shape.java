// Задача 18 Создать класс Shape с абстрактным методом draw(). Реализовать наследников Circle, Square.

abstract class Shape {
    abstract void draw();
}

class Circle extends Shape{
    void draw() {
        System.out.println("Draw a circle");
    }
}

class Square extends Shape{
    void draw() {
        System.out.println("Draw a Square");
    }
}