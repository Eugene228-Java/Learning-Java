//Пример шаблонного класса
public class MathBox<T extends Number> {
    private T num;

    public MathBox(T num) {
        this.num = num;
    }

    public double getArea() {
        return num.doubleValue()*num.doubleValue();
    }
}