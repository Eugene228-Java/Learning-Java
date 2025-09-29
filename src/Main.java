/*Задачи на циклы
Задача 1
 Проверка знака числа
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите целое число:");
        int num = sc.nextInt();
        if (num == 0){
            System.out.println("Введено число 0");
        }
        else if (num * -1 >0 ) {
            System.out.print("Число " + num);
            System.out.println(" меньше нуля");
        }
        else if (num * -1 <0){
            System.out.print("Число " + num);
            System.out.println(" больше нуля");
        }
    }
}

Задача 2
 Какое число наименьшее из трёх введённых
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите целое число:");
        int num1 = sc.nextInt();
        System.out.println("Введите целое число:");
        int num2 = sc.nextInt();
        System.out.println("Введите целое число:");
        int num3 = sc.nextInt();
        if (num1 < num2 && num1 < num3) {
            System.out.println("Число " + num1 + " минимальное");
        } else if (num2 < num1 && num2 < num3) {
            System.out.println("Число " + num2 + " минимальное");
        } else if (num3 < num1 && num3 < num2) {
            System.out.println("Число " + num3 + " минимальное");
        } else if (num2 == num1 && num2 == num3) {
            System.out.println("Все числа одинаковые");
        }
    }
}

Задача 3
 Обмен значений двух чисел
Ввод: два целых a b.
Вывод: те же два числа, но с обменом местами без третьей переменной.
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите целое число:");
        int a = sc.nextInt();
        System.out.println("Введите второе целое число:");
        int b = sc.nextInt();
        System.out.print(b + " " + a);
    }
}

Задача 4
 Безопасное деление вещественных чисел с 4 знаками после запятой, если делить на ноль выдаёт исключение
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите вещественное число:");
        float a = sc.nextFloat();
        System.out.println("Введите вещественное число:");
        float b = sc.nextFloat();
        float c = a / b;
        //Строчку 75 я посмотрел в интернете
        String formattedResult = String.format("%.4f", c); // Цифра между %, и f определяет количество знаков после
        // запятой у результата; переменная после второй запятой та , в которой лежит результат дедения.
        System.out.println(formattedResult);
        if(b == 0){
            System.out.println("Division by zero");
        }
    }
}

Задача 5
 Формат времени.
 Ввод: секунды s в диапазоне 0..86399.
 Вывод: строка HH:MM:SS с ведущими нулями.
import java.util.Scanner;
public final class Main {
    public static String secondsToHMS(int totalSeconds) {//метод secondsToHMS обрабатывает исключения
        //обработка исключений рассматривается в книга Шилдта в главе 10
        if (totalSeconds < 0 || totalSeconds > 86399) {
            throw new IllegalArgumentException("Секунды должны быть в диапазоне 0..86399");
        }
        int hours = totalSeconds / 3600;//1 час это 3600 секунд, / возвращает целое от деления без остатка
        int minutes = (totalSeconds % 3600) / 60;//1 минута это 60 секунд, % 3600 отнимает от введенного значения часы
        int seconds = totalSeconds % 60;// остаток от деления введенного значения на 60 и есть секунды
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Введите количество секунд от 0 до 86399: ");
            if (!sc.hasNextInt()) {//если введено не целое число
                System.out.println("Ошибка: введите целое число.");
                return;
            }
            int val = sc.nextInt();
            try {
                String result = secondsToHMS(val);
                System.out.println("Результат: " + result);
            } catch (IllegalArgumentException ex) {
                System.out.println("Введено неверное значение: " + ex.getMessage());
            }
        }
    }
}

Задача 6
Нормализация угла
Ввод: угол alpha (целое, может быть отрицательным).
Вывод: эквивалентный угол в диапазоне [0, 360).
import java.util.Scanner;
import java.lang.Math;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите значение угла (можно отрицательное):");
        int alp = sc.nextInt();
        if (alp < 0){
            alp = Math.abs(alp);//модуль числа
        }
        if (alp >= 360) {
            int equ = alp % 360;
            System.out.println(equ);
        }
    }
}

Задача 7
 Сумма и разворот цифр трёхзначного числа
Ввод: трёхзначное целое n (может быть отрицательным)
Вывод: сумма цифр и число с обратным порядком цифр
import java.util.Scanner;
import java.lang.Math;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isNegative = n < 0;
        if (isNegative) {
            n = Math.abs(n);
        }
        else {
            n = Math.abs(n);
        }
        int hundreds = n / 100;// / возвращает результат деления без остатка
        int tens = (n / 10) % 10;
        int units = n % 10;
        int sum = hundreds + tens + units;
        int reverse = units * 100 + tens * 10 + hundreds;
        System.out.printf("n = %d → сумма цифр: %d, разворот: %d%n", n, sum, reverse);
    }
}

Задача 8
Квартал на плоскости
Ввод: координаты x y (вещественные).
Вывод: I, II, III, IV, либо Axis — если точка на осях
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите координату x (вещественную):");
        float x = sc.nextFloat();
        System.out.println("Введите координату y (вещественную):");
        float y = sc.nextFloat();
        if ((x == 0 && y >= -1 && y<=1)||(y == 0 && x>=-1 && x<=1 )) {
            System.out.println("Axis");
        }
        if (x > 0 && x < 1 && y > 0 && y < 1) {
            System.out.println("I");
        }
        if (x > 0 && x < 1 && y > -1 && y < 0) {
            System.out.println("II");
        }
        if (x > -1 && x < 0 && y > -1 && y < 0) {
            System.out.println("III");
        }
        if (x > -1 && x < 0 && y > 0 && y < 1) {
            System.out.println("IV");
        }
    }
}

Задача 9
Попадание в прямоугольник
Ввод: x y left bottom right top.
Вывод: Inside/Outside/Border(Внутри/Снаружи/Граница).
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите координату x1:");
        float x1 = sc.nextFloat();
        System.out.println("Введите координату y1:");
        float y1 = sc.nextFloat();
        System.out.println("Введите координату x2:");
        float x2 = sc.nextFloat();
        System.out.println("Введите координату y2:");
        float y2 = sc.nextFloat();
        System.out.println("Введите координату точки xm:");
        float xm = sc.nextFloat();
        System.out.println("Введите координату точки ym:");
        float ym = sc.nextFloat();
        if ((xm >= x1 || xm <= x2)&&(ym >= y1 || ym <= y2)){
            System.out.println("Точка принадлежит прямоугольнику");
        }
        else System.out.println("Точка не принадлежит прямоугольнику");
    }
}

Задача 10
Круг
Ввод: x y r — центр считается (0,0).
Вывод: Inside/Outside/Border по расстоянию до центра.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите координату x:");
        double x = sc.nextDouble();
        System.out.println("Введите координату y:");
        double y = sc.nextDouble();
        float R = Math.sqrt(Math.pow(x , 2) + Math.pow(y , 2));//Метод Math.pow возводит число в степень: до запятой число, которое возводят в степень, после запятой сама степень
        System.out.println("Введите координату r:");
        float r = sc.nextFloat();
        if (r < R){
    System.out.println("Введите координату r:");
                  }
          }
}

Задача 11
Тариф со ступенями
Ввод: сумма покупки s.
Правило: до 1000 — без скидки; 1000–5000 — 3%; свыше 5000 — 7%.
Вывод: цена к оплате (две цифры после запятой).
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите сумму покупки:");
        float s = sc.nextFloat();
        if (s < 0){
            System.out.println("Введено неверное значение");
        }
        else if (s >= 0 && s < 1000){
            String formattedResult = String.format("%.2f", s);
            System.out.println("Цена к оплате " + formattedResult);
        }
        else if (s >= 1000 && s <= 5000){
            String formattedResult = String.format("%.2f", s);
            System.out.println("Цена к оплате " + formattedResult);
            // если число вещественное ставится точка, а не запятая
        }
        else if (s > 5000){
            String formattedResult = String.format("%.2f", s * 0.93f);// для float пишется f после значения , для double d
            System.out.println("Цена к оплате " + formattedResult);
        }
    }
}

Задача 12
Калькулятор-один-оператор
Ввод: a op b, где op — один символ из + - * / %.
Вывод: результат или Unknown operator / Division by zero (в случае деления на ноль).
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите число:");
        float a = sc.nextFloat();
        System.out.println("Введите второе число:");
        float b = sc.nextFloat();
        System.out.println("Выберите операцию:");
        char op = sc.next().charAt(0);//sc.next().charAt(0) это метод для считывания единичного символа
        if (op != '+' && op!= '-' && op != '*' && op!= '/' && op != '%'){
            System.out.println("Unknown operator");
        }
        if (op == '+'){
            System.out.println(a + b);
        }
        else if (op == '-'){
            System.out.println(a - b);
        }
        else if (op == '*'){
            System.out.println(a * b);
        }
        else if (op == '/'){
            System.out.println(a / b);
        if (b == 0){
            System.out.println("Division by zero");
        }
        }
        else if (op == '%'){
            System.out.println(a % b);
        }
    }
}

Задача 13
Линейное уравнение
Ввод: a b для a·x + b = 0.
Вывод: No solution, Infinitely many solutions или значение x.
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите а");
        float a = sc.nextFloat();
        System.out.println("Введите b");
        float b = sc.nextFloat();
        float x = -b / a;
        if (a == 0){
            System.out.println("b = 0");
        }
        else if (b == 0){
            System.out.println("Infinitely many solutions");
        }
        else if (a == 0 && b == 0){
            System.out.println("0");
        }
        else {
            System.out.println(x);
        }
    }
}

Задача 14
Квадратное уравнение — классификация
Ввод: a b c.
Вывод: No real roots, One root, Two roots (значения не требуются).
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите а");
        float a = sc.nextFloat();
        System.out.println("Введите b");
        float b = sc.nextFloat();
        System.out.println("Введите c");
        float c = sc.nextFloat();
        float D = (b * b) - (4 * a * c);
        double x1 = (-b + Math.sqrt(D)) / (2 * a);
        //квадратный корень вычисляется с помощью Math.sqrt(D)
        double x2 = (-b - Math.sqrt(D)) / (2 * a);
        if (a == 0){
            System.out.println("No real roots");
        }
        System.out.println("D = " + D);
        System.out.println("x1 = " + x1);
        System.out.println("x2 = " + x2);
    }
}

Задача 15
Количество дней в месяце
Ввод: month year.
Вывод: 28/29/30/31. Год високосный по Григорианскому правилу.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int days;
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите месяц:");
        int month = sc.nextInt();
        System.out.println("Введите год:");
        int year = sc.nextInt();
        switch (month) {//в зависимости от введённого месяца (кейса) переменной days присваивается определённое значение
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                days = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;
            case 2:
                if (year % 4 == 0) {//если год високосный в феврале 29 дней
                    days = 29;
                }
                else {//если год не високосный в феврале 28 дней
                    days = 28;
                }
                break;
            default:
                days = -1;//на случай некорректного месяца
        }
        if (days == -1) {
            System.out.println("Invalid month");
        }
        else {
            System.out.println(days);
        }
    }
}

Задача 16
Проверка даты
Ввод: dd mm yyyy.
Вывод: Valid/Invalid.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите день:");
        int dd = sc.nextInt();
        System.out.println("Введите месяц:");
        int mm = sc.nextInt();
        System.out.println("Введите год:");
        int yyyy = sc.nextInt();
        if (dd < 1 || mm < 1 || yyyy < 0 || dd > 31 || mm > 12) {
            System.out.println("Invalid");
        }
        else if (mm == 4 || mm == 6 || mm == 9 || mm == 11) {//если месяц апрель, июль, сентябрь или ноябрь
                if (dd > 30 || dd < 1) {//дней в месяце 30
                    System.out.println("Invalid");
                }
            }
        else if (mm == 2 && yyyy % 4 != 0) {//если год не високосный
                if (dd > 28 || dd < 1) {//дней в феврале 28
                    System.out.println("Invalid");
                }
            }
        else if (mm == 2 && yyyy % 4 == 0) {//если год високосный
                if (dd > 29 || dd < 1) {//дней в феврале 29
                    System.out.println("Invalid");
                }
            }
        else {
            System.out.println("Valid");
             }
         }
    }

Задача 17
Склеивание ФИО
Ввод: surname name patronymic.
Вывод: строка формата Фамилия N.P. (первые буквы имени и отчества
 с точками). Регистр не важен.
это можно сделать через массив (буквы - элементы массива)
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите фамилию:");
        String sur = sc.nextLine();
        System.out.println("Введите имя:");
        String nam = sc.nextLine();
        char N = nam.charAt(0);
        System.out.println("Введите отчество:");
        String pat = sc.nextLine();
        char P = pat.charAt(0);//после равно оператор для считывания единичного символа: до точки название строки, с которой считывают (в жанном случае pat), после точки CharAt и в круглых скобках номер считываемого символа
        System.out.println(sur + " " + N + '.' + " " + P + '.');
    }
}

Задача 18
Сравнение строк без регистра
Ввод: две строки s1, s2.
Вывод: Equal/Not equal — сравнить, игнорируя регистр
и лишние пробелы по краям.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите первую строку:");
        String s1 = sc.nextLine();
        System.out.println("Введите вторую строку:");
        String s2 = sc.nextLine();
        s1.trim();//метод trim удаляет пробелы по краям строки
        s2.trim();//метод trim удаляет пробелы по краям строки
        if (s1.length() == s2.length()) {//метод length возвращает длину строки
            System.out.println("Equal");
        }
        else {
            System.out.println("Not equal");
        }
    }
}

Задача 19
Проверка e-mail (очень упрощённо)
Ввод: строка email.
Условие: содержит ровно один @, в домене есть хотя бы одна точка, нет пробелов в начале/конце.
Вывод: OK/Invalid.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите e-mail:");
        String email = sc.nextLine();
        email.trim();//метод trim убирает пробелы по краям
        //Строки 512-520 цикл для подсчета количества определённого символа
        int count1 = 0;
        for (int i = 0; i < email.length(); i++){//метод length возвращает длину строки
            if (email.charAt(i) == '@')  {//метод charAt выбирает определенный символ
                  count1++;
            }
        }
        if (count1 != 1){
            System.out.println("Invalid");
        }
        else {
            System.out.println("OK");
        }
        //Строки 525-533 цикл для подсчета количества определённого символа
        int count2 = 0;
        for (int j = 0; j < email.length(); j++){//метод length возвращает длину строки
            if (email.charAt(j) == '.')  {//метод charAt выбирает определенный символ
                count2++;
            }
        }
        if (count2 < 1){
            System.out.println("Invalid");
        }
        else {
            System.out.println("OK");
        }
    }
}

Задача 20
Кусочно-заданная функция
Ввод: вещественное x.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите вещественное x:");
        String x = sc.nextLine();
        float f;
    }
}*/



/*Задачи на классы
1. Класс Rectangle
Создайте класс Rectangle с полями width и height.
Добавьте методы:
area() — возвращает площадь,
perimeter() — возвращает периметр.
public class Main {
    float width = 2.3f;
    float height = 4.5f;
    float area() {//метод вычисления площади (метод без параметров)
        return width * height;
    }
    float perimeter() {//метод вычисления периметра (метод без пааметров)
        return width * 2 + height * 2;
    }
    public static void main(String[] args) {
        Main rectangle = new Main();//создание обьекта класса Rectangle
        System.out.println("Площадь прямоугольника равна: " + rectangle.area());
        System.out.println("Периметр прямоугольика равен: " + rectangle.perimeter());
    }
}

2. Класс Circle
Создайте класс Circle с полем radius.
Добавьте методы:
area() — вычисляет площадь круга,
circumference() — длина окружности.
import java.util.Scanner;
public class Main {
 float radius;
 Main(float r){//конструктор с параметрами
     Scanner sc = new Scanner(System.in);
     System.out.println("Введите радиус:");
     r = sc.nextFloat();
     radius = r;
    }
   double area(){
      return 3.14 * Math.pow(radius, 2);
   }
   double circumference(){
     return 2 * 3.14 * radius;
   }
   public static void main(String[] args){
     Main Circle = new Main(0);
     System.out.println(Circle.area());
     System.out.println(Circle.circumference());
   }
}

3. Класс Student
Создайте класс Student с полями name, age, grade.
Добавьте метод printInfo(), который выводит данные студента.
Всплывает ошибка, когда вводишь дробное grade
import java.util.Scanner;
public class Main {
    String name;
    int age;
    double grade;
    Main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите имя:");
        name = sc.nextLine();
        System.out.println("Введите возраст:");
        age = sc.nextInt();
        System.out.println("Введите оценку:");
        grade = sc.nextDouble();
    }
     void printInfo(){
        System.out.println(name + age + grade);
    }
    public static void main(String[] args){
        Main Student = new Main();
        Student.printInfo();
    }
}

4. Класс Book
Создайте класс Book с полями title, author, year.
Добавьте метод printDescription(), выводящий информацию о книге.
import java.util.Scanner;
public class Main {
    String title;
    String author;
    int year;
    Main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите описание:");
        title = sc.nextLine();
        System.out.println("Введите автора:");
        author = sc.nextLine();
        System.out.println("Введите год:");
        year = sc.nextInt();
    }
     void printDescription(){
        System.out.println(title + " " + author + " " + year);
    }
    public static void main(String[] args){
        Main Book = new Main();
        Book.printDescription();
    }
}

5. Класс Calculator
Создайте класс Calculator с методами:
add(int a, int b)
subtract(int a, int b)
multiply(int a, int b)
divide(int a, int b) (учитывая деление на ноль).
import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    float add(int a, int b) {
        return a + b;
    }
    float subtract(int a, int b) {
        return a - b;
    }
    float multiply(int a, int b) {
        return a * b;
    }
    double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Делить на 0 нельзя!");
        }
        return (double) a / b;
    }
    public static void main(String[] args){
        Main calculator = new Main();
        System.out.println("Выберите операцию:");
        char sign = sc.next().charAt(0);
        System.out.println("Введите а:");
        int a = sc.nextInt();
        System.out.println("Введите b:");
        int b = sc.nextInt();
        if(sign == '+'){
                System.out.println(calculator.add(a, b));
        }
        else if(sign == '-'){
            System.out.println(calculator.subtract(a, b));
        }
        else if(sign == '*'){
            System.out.println(calculator.multiply(a, b));
        }
        else if(sign == '/'){
            System.out.println(calculator.divide(a, b));
        }
    }
}

6. Класс Car
Создайте класс Car с полями brand, model, year.
Добавьте метод startEngine(), который выводит сообщение о запуске двигателя.
public class Main {
    String brand;
    String model;
    String year;
    void startEngine(){
        System.out.println("Start");
    }
    public static void main(String[] args){
        Main Car = new Main();
        Car.startEngine();
    }
}

7. Класс TemperatureConverter
Создайте класс TemperatureConverter с методами:
celsiusToFahrenheit(double c)
fahrenheitToCelsius(double f).
8. Класс Person
Создайте класс Person с полями firstName и lastName.
Добавьте метод getFullName(), возвращающий полное имя.
9. Класс Triangle
Создайте класс Triangle с тремя сторонами.
Добавьте методы:
perimeter() — возвращает периметр,
area() — вычисляет площадь по формуле Герона.*/



/*Задачи на методы
import java.util.Scanner;
public class Main {
    //1. sum
 Подпись: public static int sum(int a, int b)
 Описание: вернуть сумму двух целых.
    public static int sum(int a, int b) {
        return a + b;
    }

    //2. isEven
 public static boolean isEven(int n)
 Вернуть true, если число чётное.
    public static boolean isEven(int n) {
        if (n % 2 == 0){
            return true;
        }
        else return false;
    }
    //3. max3
 public static int max3(int a, int b, int c)
 Вернуть максимум из трёх целых.

    public static int max3(int a, int b, int c) {
        if (a > b && a > c) {
            return a;
        }
        else if (b > a && b > c) {
            return b;
        }
        else {//должно заканчиваться на else
            return c;
        }
    }

    //4. abs
 public static int abs(int n)
 Вернуть модуль целого числа без использования Math.abs.
    public static int abs(int n) {
        if (n < 0) {
            return n * -1;
        }
        else return n;
    }

    //5. clamp
 public static int clamp(int value, int min, int max)
 Ограничить value в диапазоне [min, max].
    public static int clamp(int value, int min, int max) {
        if (value >= min && value <= max) {
            return 0;
        }
       else return -1;
    }

    //6. repeat
 public static String repeat(String s, int times)
 Вернуть строку, состоящую из s, повторённой times раз.
 Если times <= 0, вернуть пустую строку.
    public static String repeat(String s, int times) {
        if (times <= 0) {
            return "";
        }
        StringBuilder sc = new StringBuilder();//выделяем память
        for (int i = 0; i < times; i++) {
            sc.append(s);//выводим n количество раз
        }
        return sc.toString();//выводим на экран
    }

    //7. countVowels
 public static int countVowels(String s)
 Посчитать количество гласных букв (a, e, i, o, u, а, о, у, э, ы, я, ю, и, е, ё) без учёта регистра.
    public static int countVowels(String s) {
        if (s == null) return 0;//если строка пустая возвращаем 0
        s = s.toLowerCase(java.util.Locale.ENGLISH);//переводим всю строку(Английские буквы) в нижний регистр
        int count = 0;//строки 820-826 цикл для подсчёта количества определённого элемента в строке
        for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
        count++;
        }
    }
        return count;
}
    //8. isPalindrome
 public static boolean isPalindrome(String s)
 Вернуть true, если строка — палиндром (игнорировать регистр и небуквенно-цифровые символы).
    public static boolean isPalindrome(String s) {
        if (s == null) return false;
        StringBuilder t = new StringBuilder(s.length());//выделяем память для строки
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);//переменная для хранения символа строки
            if (Character.isLetterOrDigit(c)) {//если символ является буквой или цифрой
                t.append(Character.toLowerCase(c));//переводим его в нижний регистр и выводим на экран
            }
        }
        int n =  t.length();
        for (int i = 0; i < n/2; i++) {//проверяем до середины
            if (t.charAt(i) != t.charAt(n-i-1)) {//если первый символ совпадает с последним, 2 с предполедним и т.д. это и есть полиндром
                return false;
            }
        }
        return true;
    }

    //9. factorial
 public static long factorial(int n)
 Вернуть n! для 0 <= n <= 20. Для некорректных n бросить IllegalArgumentException.
    public static long factorial(int n) {
        long fact = 1;//произведение в факториале всегда идет с единицы
        if (n >= 0 && n <= 20) {
            for (int i = 1; i <= n; i++) {//умножаем начиная с единицы (1*2*3 и так до n(включая, так как перед n стоит <=))
                fact *= i;//умножаем начиная с единицы (1*2*3 и так до n)
            }
        }
        return fact;
    }

    //10. fibonacci
 public static long fibonacci(int n)
 Вернуть n-е число Фибоначчи (f(0)=0, f(1)=1). Требование: итеративное решение.
    public static  long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be positive");
        if (n < 2) return n;
        long a = 0, b = 1, c;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    //11. gcd
 public static int gcd(int a, int b)
 Вернуть наибольший общий делитель (алгоритм Евклида). Обрабатывать отрицательные.
    public static int gcd(int a, int b) {
        while (b != 0) {
            int c = b;//кладём изначальное значение b в новую переменную
            b = a % b;//остаток от деления большего числа на меньшее
            a = b;//заменяем меньшее число на остаток
            a = c;//заменяем большее число на меньшее
        }
        return a;
    }

    //12. average
 public static double average(int[] arr)
 Вернуть среднее арифметическое массива. Для пустого массива — IllegalArgumentException.
    public static float average(int[] arr) {
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {//алгоритм для вычисления суммы элементов массива
            sum += arr[i];
        }
        return (float) sum / (float) n;
    }

    //13. minIndex
 public static int minIndex(int[] arr)
 Вернуть индекс первого минимального элемента. Пустой массив — IllegalArgumentException.
    public static int minIndex(int[] arr) {
        if (arr == null || arr.length == 0)
            throw new IllegalArgumentException("array is null or empty");
        int minIdx = 0;
        int minVal = arr[0];//обьявляем первый элемент минимальным
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minVal) {//если значение какого-то элемента меньше первого
                minVal = arr[i];//приравниваем его к минимальному
                minIdx = i;//и записываем его индекс в переменную minIdx
            }
        }
        return minIdx;
    }

    //14.        normalizeSpaces
 public static String normalizeSpaces(String s)
 Свести все подряд идущие пробелы к одному и убрать пробелы по краям (не использовать split("\\s+")).
    public static String normalizeSpaces(String s){

    }

16. toTitleCase
 public static String toTitleCase(String s)
 Преобразовать строку так, чтобы каждое слово начиналось с заглавной буквы, остальные — в нижнем регистре. Слова отделяются пробелами и/или знаками препинания.
      public static String toTitleCase(String s){
           s = s.toLowerCase();

          return s;
      }

    public static void main(String[] args){
        System.out.println("Task 1:" + sum(3, 5));
        System.out.println("Task 2:" + isEven(6));
        System.out.println("Task 3:" + max3(4,7,9));
        System.out.println("Task 4:" + abs(-7));
        System.out.println("Task 5:" + clamp(5, 0,3));
        System.out.println("Task 6:" + repeat("h", 5));
        System.out.println("Task 7:" + countVowels("абв"));
        System.out.println("Task 8:" + isPalindrome("tenet"));
        System.out.println("Task 9:" + factorial(5));
        System.out.println("Task 10:" + fibonacci(5));
        System.out.println("Task 11:" + gcd(18, 30));
        int[] arr1 = {1,2,3,4,5};//Задача 12 обьявляем массив в main
        System.out.println("Task 12:" + average(arr1));//кладем в параметр метода average название массива(в данном случае arr)
        int[] arr2 = {1,5,9};
        System.out.println("Task 13:" + minIndex(arr2));
        System.out.println("Task 14:" );
        System.out.println("Task 15:" );
          System.out.println("Task 16:" + toTitleCase("JAVA IS GOOD"));
        System.out.println("Task 17:" );
        System.out.println("Task 18:" );
        System.out.println("Task 19:" );
        System.out.println("Task 20:" );
    }
}

15.        join
public static String join(String[] parts, String sep)
        Склеить элементы массива строк через разделитель sep без String.join.

16.        toTitleCase
public static String toTitleCase(String s)
        Преобразовать строку так, чтобы каждое слово начиналось с заглавной буквы, остальные — в нижнем регистре. Слова отделяются пробелами и/или знаками препинания.

17.        uniqueChars
public static boolean uniqueChars(String s)
        Вернуть true, если все символы в строке уникальны (учитывать регистр). Нельзя использовать дополнительные коллекции размером > O(1) от алфавита; допускается булев массив фиксированного размера для Unicode BMP или ASCII по условию задачи (примите решение и документируйте).

18.        binarySearch
public static int binarySearch(int[] sorted, int target)
        Итеративный бинарный поиск по неубывающему массиву. Вернуть индекс найденного элемента или -1, если нет.

19.        rotateRight
public static void rotateRight(int[] arr, int k)
        Циклически сдвинуть массив вправо на k позиций in-place, O(1) доп. памяти, O(n) времени.

20.        isAnagram
public static boolean isAnagram(String a, String b)
        Проверить, являются ли строки анаграммами (игнорировать регистр и пробелы/знаки препинания). Решение без сортировки строк: через подсчёт частот.
*/


//Задачи на исключения
/*import java.io.*;
import java.nio.file.*;
import java.sql.SQLException;
import java.util.*;
*/
//public class Main {

//Задача 1 Деление с проверкой
    /*public static int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("b must not be 0");
        return a / b;
    }

    //Задача 2 Парсинг числа
    public static int parsePositiveInt(String s) {
        if (s == null) throw new NullPointerException();
        try {
            int value = Integer.parseInt(s);//парсинг строки в число, например "123" преобразуется в 123
            if (value <= 0) throw new IllegalArgumentException();
            return value;
        } catch (NumberFormatException e) {//если введено не число
            throw new IllegalArgumentException("not a number", e);
        }
    }

    //Задача 3 Символ по индексу
    public static char charAt(String s, int i) {
        if (s == null) throw new NullPointerException();
        if (i < 0 || i >= s.length()) throw new IndexOutOfBoundsException();
        return s.charAt(i);
    }

    //Задача 4 Среднее по массиву
    public static double avg(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException();
        long sum = 0;
        for (int val : a) {
            long next = sum + val;
            if ((val > 0 && next < sum) || (val < 0 && next > sum)) {//учитываем переполнение суммы
                throw new ArithmeticException("overflow");
            }
            sum = next;
        }
        return (double) sum / a.length;
    }

    //Задача 5 Корень из числа
    public static double safeSqrt(double x) {
        if (x < 0) throw new IllegalArgumentException("x < 0");
        return Math.sqrt(x);
    }

    //Задача 6 Факториал с проверкой
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException();
        long result = 1;
        for (int i = 2; i <= n; i++) {
            if (Long.MAX_VALUE / result < i)//метод MAX_VALUE вычисляет максимальное значение типа (в данном случае long)
                throw new ArithmeticException("overflow");
            result *= i;
        }
        return result;
    }

    //Задача 7 Поиск минимального элемента
    public static int minIndex(int[] b) {
        if (b == null || b.length == 0) throw new IllegalArgumentException();
        int minIdx = 0;
        for (int i = 1; i < b.length; i++) {
            if (b[i] < b[minIdx]) minIdx = i;
        }
        return minIdx;
    }

    //Задача 8 parseOrDefault
    public static int parseOrDefault(String s, int def) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return def;
        }
    }

    //Задача 9 Чтение первой строки
    public static String readFirstLine(Path path) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path)) {//bw это ссылочная переменная обьекта BufferedReader, path это адрес файла, с которого читаем
            return br.readLine();//метод readLine читает первую строку в файле
        }
    }

    //Задача 10 Подсчёт строк
    public static long countLines(Path path) {
        try {
            return Files.lines(path).count();//метод подсчёта строк в файле
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    //Задача 11 Копирование файла
    public static void copy(Path src, Path dst, boolean overwrite) throws IOException {
        if (!Files.exists(src)) throw new FileNotFoundException();
        if (Files.exists(dst) && !overwrite) throw new IOException("exists");
        try (InputStream in = Files.newInputStream(src);//Открываем входной поток для чтения данных из исходного файла(src)
             OutputStream out = Files.newOutputStream(dst)) {//Открываем выходной поток для записи данных в целевой файл(dst)
            in.transferTo(out);//переносим все байты из входного потока (in) в выходной поток (out).
        }
    }

    //Задача 12 Валидация email
    public static void validateEmail(String email) {
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("bad email");
    }

    //Задача 13 Поиск по карте
    public static <K, V> V getRequired(Map<K, V> map, K key) {//метод работает с картой, поэтому пишем <K, V> V перед названием метода
        if (map == null) throw new NullPointerException();
        if (!map.containsKey(key)) throw new NoSuchElementException();
        return map.get(key);
    }

    //Задача 14 Стек с кастомным исключением
    public static class EmptyStackException extends RuntimeException {
    }

    public static class MyStack<T> {
        private final Deque<T> stack = new ArrayDeque<>();

        public void push(T item) {
            stack.push(item);
        }

        public T pop() {
            if (stack.isEmpty()) throw new EmptyStackException();
            return stack.pop();
        }
    }

    //Задача 15 Multi-catch
    //Перехват нескольких исключений
    //int safeDivideFromStrings(String a, String b) — парсинг и деление. В одном catch (multi-catch) обработать NumberFormatException | ArithmeticException и пробросить IllegalArgumentException.
    public static int safeDivideFromStrings(String a, String b) {
        try {
            int x = Integer.parseInt(a);
            int y = Integer.parseInt(b);
            return divide(x, y);
        } catch (NumberFormatException | ArithmeticException e) {//в одном catch обрабатываем два исключения
            throw new IllegalArgumentException(e);//пробрасываем исключение
        }
    }

    //Задача 16 Финализация ресурса
    //void writeLine(Path path, String line) — при записи перехватить IOException, в finally (или try-with-resources) гарантировать закрытие.
    public static void writeLine(Path path, String line) {
        try (BufferedWriter bw = Files.newBufferedWriter(path)) {//bw это ссылочная переменная обьекта BufferedWriter, path это адрес файла, в который записываем
            bw.write(line);//метод для записи строки
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Задача 17 Оборачивание исключений
    //void callService() — внутри вызвать метод, который бросает SQLException. Перехватить и обернуть в RuntimeException с initCause/chaining.
    public static void callService() {
        try {
            simulateSql();
        } catch (SQLException e) {
            throw new RuntimeException("SQL error", e);
        }
    }

    private static void simulateSql() throws SQLException {
        throw new SQLException("db error");
    }

    //Задача 18 Повторная попытка
    //String readWithRetry(Path path, int retries) — при IOException делать до retries попыток. Если не удалось — пробросить последнее исключение.
    public static String readWithRetry(Path path, int retries) throws IOException {
        IOException last = null;
        for (int i = 0; i < retries; i++) {
            try {
                //Этот метод описан в задаче 9
                return readFirstLine(path);
            } catch (IOException e) {
                last = e;
            }
        }
        throw last;
    }

    //Задача 19 Проверка диапазона индексов
    public static void checkSubarray(int[] a, int from, int to) {
        Objects.requireNonNull(a);
        if (from < 0 || to > a.length || from > to) throw new IndexOutOfBoundsException();
    }

    //Задача 20 Валидация порта
    public static void validatePort(int port) {
        if (port < 1 || port > 65535) throw new IllegalArgumentException("invalid port");
    }
    */

//Задача 21 Парсинг числа
    /*public static void parseNumber() {
        try {
            String text = "abc";
            int n = Integer.parseInt(text);
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Error parsing number " + e.getMessage());//getMessage() выводит суть ошибки (в данном случае NumberFormatException)
        }
    }*/

//public static void main(String[] args) {
//System.out.println("Task 1: " + divide(3, 0));
//System.out.println("Task 2: " + parsePositiveInt("123"));
//System.out.println("Task 3: " + charAt("java",1));
//int[] a = {3,5,7,10};
//System.out.println("Task 4: " + avg(a));
//System.out.println("Task 5: " + safeSqrt(-6));
//System.out.println("Task 6: " + factorial(-1));
//int[] b = {3,1,5,7};
//System.out.println("Task 7: " + minIndex(b));
//System.out.println("Task 8: " + parseOrDefault("12a", 4));
//Реализация задания 9 (и работы с файлами в общем) через main
        /*Path filePath = Paths.get("C:/Users/user/Desktop/Черновик для работы с файлами java.txt");//с помощью метода Paths.get кладём в переменную filePath путь к файлу
        try {
            String firstLine = readFirstLine(filePath);//читаем первую строку нашим методом readFirstLine (в скобки кладём переменную filePath с путём к файлу) и записываем её в новую строку firstLine
            if (firstLine != null) {
                System.out.println(firstLine);//выводим эту новую строку на экран
            } else {
                System.out.println("File is empty or does not contain any lines.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }*/
//Задание 10
        /*Path filePath = Paths.get("C:/Users/user/Desktop/Черновик для работы с файлами java.txt");
        long count = countLines(filePath);
        System.out.println("Number of strings is: " + count);*/
//Задание 11
        /*Path filePath1 = Paths.get("C:/Users/user/Desktop/Черновик для работы с файлами java.txt");
        Path filePath2 = Paths.get("C:/Users/user/Desktop/Черновик 2.txt");
        try {
            copy(filePath1,filePath2,true);
        } catch (IOException e) {
            e.printStackTrace();
        }*/
//Реализация задания 13 (и работы с картой в общем)
// Создаем карту (Map) строк и целых чисел
        /*HashMap<String, Integer> ageMap = new HashMap<>();//Создаём новую карту с названием ageMap
        //Добавляем элементы в карту
        ageMap.put("Алексей", 30);
        ageMap.put("Мария", 25);
        ageMap.put("Иван", 35);
        //Получаем значение по ключу
        int ageOfMaria = ageMap.get("Мария"); //ageOfMaria будет равно 25
        //Выводим это значение на экран
        System.out.println(ageOfMaria);//На экран выведется 25, так как это значение ключа Мария
        getRequired(ageMap,"Мария");//реализация нашего метода*/
//Задание 16
        /*Path filePath = Paths.get("C:/Users/user/Desktop/Черновик для работы с файлами java.txt");
        writeLine(filePath,"First line");*/
//Задача 17
//callService();
//Задача 18
        /*Path filePath = Paths.get("C:/Users/user/Desktop/Черновик для работы с файлами java.txt");
        try {
            readWithRetry(filePath,3);
        } catch (IOException e) {
            e.printStackTrace();
        }*/
//Задача 21
//parseNumber();
//}
//}



// Задачи на ООП(обьектно-ориентированное программирование)

/*public class Main {

// Блок 1. Базовые конструкции (функции, условия, циклы)

    // Задача 1 Написать функцию, которая принимает два числа и возвращает их сумму.
    public static double sum(double num1, double num2) {
        return num1 + num2;
    }

    // Задача 2 Создать функцию, которая проверяет, является ли число чётным.
    public static boolean isEven(int a) {
        if (a % 2 == 0) return true;
        else return false;
    }

    // Задача 4 Создать программу, которая считает факториал числа с помощью цикла for.
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Задача 5 Написать метод, который принимает массив целых чисел и возвращает наибольшее значение.
    public static int highVal(int[] b) {
        int highValue = b[0];
        for (int i = 1; i < b.length; i++) {
            if (b[i] > highValue) {
                highValue = b[i];
            }
        }
        return highValue;
    }

// Блок 2. Работа со строками и массивами

    // Задача 6 Создать метод, который считает количество гласных букв в строке.
    public static int numOfVowels(String string) {
        int count = 0;
        for (int i = 0; i < string.length(); i++) {
            string.toLowerCase();
            if (string.charAt(i) == 'a' || string.charAt(i) == 'e' || string.charAt(i) == 'i' || string.charAt(i) == 'o' || string.charAt(i) == 'u' || string.charAt(i) == 'y') {
                count++;
            }
        }
        return count;
    }

// Задача 7 Реализовать программу, которая разворачивает массив в обратном порядке.
    public static void revMas(int[] mas) {
        int firstElem = mas[0];
        int lastElem = mas.length - 1;
        while (firstElem < lastElem){
            int n = firstElem;
            firstElem = lastElem;
            lastElem = n;
            firstElem++;
            lastElem--;
        }
        for (int c: mas){
            System.out.println();
        }
    }

    // Задача 8 Написать функцию, которая проверяет, является ли строка палиндромом.
    public static boolean isPalindrome(String string) {
        if (string == null || string.length() == 0) throw new NullPointerException();
        String lowString = string.toLowerCase();
        int len = lowString.length();
        for (int i = 0; i < len / 2; i++) {
            if (lowString.charAt(i) == lowString.charAt(len - i - 1)) {
                return true;
            }
        }
        return false;
    }

    // Задача 9 Создать метод, который возвращает сумму всех элементов двумерного массива.
    public static int sumMatrix(int[][] Matrix) {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                sum += Matrix[i][j];
            }
        }
        return sum;
    }

    // Задача 10 Написать программу, которая находит минимальный и максимальный элементы массива и меняет их местами.
    public static int findMin(int[] c) {
        int minVal = c[0];
        for (int i = 1; i < c.length; i++) {
            if (c[i] < minVal) {
                minVal = c[i];
            }
        }
        return minVal;
    }

    public static int findMax(int[] c) {
        int maxVal = c[0];
        for (int i = 1; i < c.length; i++) {
            if (c[i] > maxVal) {
                maxVal = c[i];
            }
        }
        return maxVal;
    }

    public static void minIsMax(int[] c) {
        int max = findMax(c);
        int min = findMin(c);
        int rev = max;
        max = min;
        min = rev;
        System.out.print(max + " ");
        System.out.print(min + " ");
    }

    public static void main(String[] args) {
        System.out.println("Task 1: " + sum(5.7, 4.3));
        System.out.println("Task 2: " + isEven(5));
// Залача 3 Реализовать цикл, который выводит числа от 1 до 20.
        System.out.print("Task 3: ");
        for (int i = 1; i < 21; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Task 4: " + factorial(5));
        int[] b = {1, 5, 10};
        System.out.println("Task 5: " + highVal(b));
        System.out.println("Task 6: " + numOfVowels("Java is good"));
        System.out.println("Task 7: ");
        int[] mas = {1,2,3,4,5};
        revMas(mas);
        System.out.println("Task 8: " + isPalindrome("TenEt"));
        int[][] matrix = {{1, 2, 3, 4, 5}, {1, 2, 3, 4, 5}, {1, 2, 3, 4, 5}, {1, 2, 3, 4, 5}, {1, 2, 3, 4, 5}};
        System.out.println("Task 9: " + sumMatrix(matrix));
        int[] c = {4, 15, 7};
        System.out.print("Task 10: ");
        minIsMax(c);
        System.out.println();
        System.out.println("Task 11: ");
        Car myCar = new Car();
        myCar.setModel("Audi");
        myCar.setYear(2020);
        System.out.println("Марка машины: " + myCar.getModel());
        System.out.println("Год выпуска машины: " + myCar.getYear());
        myCar.drive();
        System.out.println("Task 12: ");
        Person person = new Person("Евгений", 21);
        person.introduce();
        System.out.println("Task 13: ");
        Rectangle rectangle = new Rectangle();
        rectangle.height = 12.34;
        rectangle.width = 56.78;
        System.out.println(rectangle.area());
        System.out.println("Task 14: ");
        BankAccount bankAccount = new BankAccount();
        bankAccount.getBalance();
        bankAccount.deposit(1000);
        bankAccount.withdraw(1000);
        System.out.println("Task 15: ");
        Dog dog = new Dog();
        dog.sound();
        Cat cat = new Cat();
        cat.sound();
        System.out.println("Task 16: ");
        Animals[] animals = new Animals[2];
        animals[0] = new Animals();
        animals[1] = new Animals();
        animals[0].setName("cats");
        System.out.println(animals[0].getName());
        animals[0].sound();
        animals[1].setName("dogs");
        System.out.println(animals[1].getName());
        animals[1].sound();
        System.out.println("Task 17: ");
        Manager manager = new Manager();
        manager.setSalary(1000);
        System.out.println(manager.getSalary());
        System.out.println("Task 18: ");
        Circle circle = new Circle();
        circle.draw();
        Square square = new Square();
        square.draw();
        System.out.println("Task 19: ");
        Bird bird = new Bird();
        bird.fly();
        System.out.println("Task 20: ");
        Playable[] playable = new Playable[2];
        playable[0] = new Guitar();
        playable[0].play();
        playable[1] = new Piano();
        playable[1].play();
    }
}*/



/*import java.util.*;

public class Main {
    public static void main(String[] args){
//Задачи на коллекции и копирующие конструкторы

//1. Класс Book
//Создай класс Book с полями title и author.
//Реализуй:
//обычный конструктор с параметрами,
//копирующий конструктор.
//Создай список ArrayList<Book> и добавь туда несколько книг.

        System.out.println("Task 1: ");
        Book The_Lord_of_the_Rings = new Book("Fantasy", "Tolkien");
        Book copy_of_book = new Book(The_Lord_of_the_Rings);
        List <Book> books = new ArrayList();
        books.add(0, The_Lord_of_the_Rings);
        books.add(1, copy_of_book);
        System.out.println(books);

//2. Класс Student

//Создай класс Student с полями name, age, grades (список оценок, ArrayList<Integer>).
//Реализуй конструктор с параметрами и копирующий конструктор.
//Создай список студентов и скопируй одного из них.

        System.out.println("Task 2: ");
        List<Student> students = new ArrayList<>();
        List<Integer> gradesOfSergey = new ArrayList<>();
        gradesOfSergey.add(8);
        gradesOfSergey.add(7);
        gradesOfSergey.add(9);
        Student student1 = new Student("Sergey", 20, (ArrayList<Integer>) gradesOfSergey);
        students.add(student1);
        Student copyOfStudent = new Student(student1);
        students.add(copyOfStudent);
        System.out.println(students);

//3. Класс Car1

//Создай класс Car1 с полями brand, model, year.
//Сделай конструктор с параметрами и копирующий конструктор.
//Добавь 3 машины в список ArrayList<Car>.

        System.out.println("Task 3: ");
        Car1 car1 = new Car1("Toyota", "Camry",2015);
        Car1 copy_of_car = new Car1(car1);
        List <Car1> cars = new ArrayList<>();
        cars.add(car1);
        cars.add(copy_of_car);
        System.out.println(cars);

//4. Класс Person

//Создай класс Person3 с полями name и hobbies (ArrayList<String>).
//Сделай конструктор с параметрами и копирующий конструктор (глубокая копия списка).
//Проверь, что изменения списка у копии не влияют на оригинал.

        System.out.println("Task 4: ");
        List hobbies = new ArrayList<String>();
        hobbies.add("Reading");
        hobbies.add("Music");
        Person3 person3 = new Person3("Valeriy", (ArrayList<String>) hobbies);
        Person3 copyOfPerson = new Person3(person3);
        List <Person3> persons3 = new ArrayList<>();
        persons3.add(person3);
        persons3.add(copyOfPerson);
        copyOfPerson.addHobby("Computer games");
        System.out.println(persons3);

//5. Класс Course

//Создай класс Course с полями title, students (ArrayList<String>).
//Сделай два конструктора:
//конструктор с параметрами,
//копирующий конструктор.
//Добавь несколько курсов в список ArrayList<Course>.

        System.out.println("Task 5: ");
        List students1 = new ArrayList<String>();
        students1.add("Join");
        students1.add("Eugene");
        Course course = new Course("Title", (ArrayList<String>) students1);
        Course copyOfCourse = new Course(course);
        List <Course> courses = new ArrayList<>();
        courses.add(course);
        courses.add(copyOfCourse);
        copyOfCourse.addStudents("Alice");
        System.out.println(courses);
    }
}*/


//Пример как использовать список в качестве параметра (расписано в классе Person1)
/*import java.util.*;

public class Main {
    public static void main(String[] args) {
       List <String> hobbies = new ArrayList<>();
       Person1 person1 = new Person1("Evgeniy", 21, (ArrayList<String>) hobbies);
       person1.addHobby("reading");
       System.out.println(person1);
    }
}*/



//Пример TreeSet
/*import java.util.TreeSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Integer> numbers = new TreeSet<>();
        numbers.add(10);
        numbers.add(-20);
        numbers.add(0);
        System.out.println(numbers);
    }
}*/



//Пример карты (map)
/*import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Alex", 25);
        map.put("Bob", 25);
        map.put("Charlie", 25);
        System.out.println(map.get("Alex"));
        System.out.println(map);
    }
}*/



//Пример использования дженериков
/*import java.util.*;

public class Main {

    public static void printList(List<? extends Number> list) {
        for (Number n : list) {
            System.out.println(n);
        }
    }


    public static void main(String[] args) {
        List<Integer> ints = new ArrayList<>();
        ints.add(1);
        ints.add(2);

        List<Double> doubles = new ArrayList<>();
        doubles.add(1.5);
        doubles.add(-10.5);

        printList(ints);
        printList(doubles);

    }
}*/



//Пример итератора
/*import java.util.*;
public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Alex");
        names.add("Maria");
        names.add("John");

        Iterator<String> it = names.iterator();

        while(it.hasNext()) {
            String name = it.next();
            System.out.println(name);
        }
    }
}*/



/*import java.util.*;
public class Main {
    public static void main(String[] args){
//Задачи на Set

//1. Создать HashSet из строк и добавить дубликаты. Убедиться, что дубликаты не сохраняются.
        System.out.println("Task 1: ");
        Set strings1 = new HashSet<String>();
        strings1.add("Java");
        strings1.add("Python");
        strings1.add("Javascript");
        strings1.add("Java");
        System.out.println(strings1);

//2. Создать LinkedHashSet и добавить элементы так, чтобы проверить порядок вставки.
        System.out.println("Task 2: ");
        Set names = new LinkedHashSet();
        names.add("Valera");
        names.add("Daria");
        names.add("Oleg");
        names.add("Valera");
        System.out.println(names);

//3. Создать TreeSet<Integer> и вывести числа в отсортированном порядке.
        System.out.println("Task 3: ");
        Set numbers1 = new TreeSet<Integer>();
        numbers1.add(7);
        numbers1.add(-7);
        numbers1.add(0);
        System.out.println(numbers1);

//4. Создать TreeSet<String> и вывести первые 3 элемента (методы first, higher).
        System.out.println("Task 4: ");
        TreeSet strings2 = new TreeSet<String>();
        strings2.add("Hello");
        strings2.add("my");
        strings2.add("name");
        strings2.add("is");
        strings2.add("Evgeniy");
        System.out.println(strings2.first());//выводит первый элемент
        System.out.println(strings2.higher("Evgeniy"));//возвращает наименьший элемент, больший, чем заданный
        System.out.println(strings2.higher("Hello"));

//5. Создать HashSet<String> и проверить, содержится ли в нём элемент "Java".
        System.out.println("Task 5: ");
        Set strings3 = new HashSet<String>();
        strings3.addAll(strings1);//добавляет все элементы из одной коллекции в другую
        System.out.println(strings3.contains("Java"));//проверяет наличие элемента в коллекции

//Задачи на  карты (Map)

//6. Создать HashMap<String, Integer>, где ключ — имя, значение — возраст. Вывести возраст по имени.

        System.out.println("Task 6: ");
        Map persons = new HashMap<String, Integer>();
        persons.put("Sasha", 25);
        System.out.println(persons.get("Sasha"));

//7. Создать LinkedHashMap<String, String> для хранения стран и столиц. Сохранить порядок вставки.

        System.out.println("Task 7: ");
        Map countries = new LinkedHashMap<String, String>();
        countries.put("Belarus", "Minsk");
        countries.put("Russia", "Moscow");
        countries.put("Great Britain", "London");
        System.out.println(countries);

//8. Создать TreeMap<Integer, String> и вывести все пары ключ–значение в порядке возрастания ключей.

        System.out.println("Task 8: ");
        Map alphabet = new TreeMap<Integer, String>();
        alphabet.put(1, 'a');
        alphabet.put(26, 'z');
        alphabet.put(4, 'd');
        System.out.println(alphabet);

//9. Создать словарь (Map<String, String>), удалить запись по ключу.

        System.out.println("Task 9: ");
        Map dictionary = new TreeMap<String, String>();
        dictionary.put("Yellow", "Жёлтый");
        dictionary.put("Red", "Красный");
        dictionary.put("Black", "Чёрный");
        dictionary.remove("Red");
        System.out.println(dictionary);

//10. Создать Map<String, Integer> для подсчёта количества слов в тексте.

        System.out.println("Task 10: ");
        Map<String, Integer> count = new HashMap();
        String testString = "Java is good";


//Задачи на итератор (Iterator)

//11. Создать список чисел и вывести все элементы с помощью Iterator.

        System.out.println("Task 11: ");
        List numbers2 = new ArrayList<Integer>();
        numbers2.add(1);
        numbers2.add(2);
        numbers2.add(3);
        Iterator iterator1 = numbers2.iterator();
        while (iterator1.hasNext()){
            System.out.println(iterator1.next());
        }

//12. Создать список строк и удалить все строки, содержащие букву "a", с помощью Iterator.remove().

        System.out.println("Task 12: ");
        List strings4 = new ArrayList<String>();
        strings4.add("abc");
        strings4.add("fgd");
        strings4.add("agd");
        Iterator<String> iterator2 = strings4.iterator();
        while (iterator2.hasNext()) {//идём по всему списку
            String strings4_next = iterator2.next();//кладём значение следующего элемента списка в переменную
            if (strings4_next.contains("a")) {
                iterator2.remove();
            }
        }
        System.out.println(strings4);

//13. Реализовать собственный класс-коллекцию, который поддерживает интерфейс Iterable и работает в for-each.

        System.out.println("Task 13: ");

//14. Создать список студентов и вывести только тех, чей возраст больше 20 лет, используя Iterator.

        System.out.println("Task 14: ");
        List students = new ArrayList();
        students.add("Sasha_21");
        students.add("Vika_19");
        students.add("Zhenia_20");
        Iterator<String> iterator = students.iterator();
        while (iterator.hasNext()){
            String students_next = iterator.next();
            if (students_next.contains("20")||students_next.contains("19")){
                iterator.remove();
            }
        }
        System.out.println(students);

//15. Создать List<Integer>, обойти его итератором и посчитать количество нечётных чисел.

        System.out.println("Task 15: ");
        List<Integer> numbers = new ArrayList();
        numbers.add(11);
        numbers.add(4);
        numbers.add(7);
        numbers.add(2);
        numbers.add(5);
        Iterator<Integer> iterator3 = numbers.iterator();
        int count1 = 0;
        while (iterator3.hasNext()){
            int numbers_next = iterator3.next();
            if (numbers_next % 2 != 0){
                count1++;
            }
        }
        System.out.println(count1);

//Задачи на компаратор (Comparable)

//16. Создать класс Book1 с полями title, pages.
//Сортировать по количеству страниц.

        System.out.println("Task 16: ");
        List<Book1> books = new ArrayList<>();
        books.add(new Book1("Book1", 100));
        books.add(new Book1("Book2", 50));
        books.add(new Book1("Book3", 150));
        Collections.sort(books);
        System.out.println(books);

//17. Создать класс Person2 с полями name, age.
//Сортировать по имени в алфавитном порядке.

        System.out.println("Task 17: ");
        List<Person2> persons2 = new ArrayList<>();
        persons2.add(new Person2("Alina", 20));
        persons2.add(new Person2("Vlad", 26));
        persons2.add(new Person2("Katya", 16));
        Collections.sort(persons2);
        System.out.println(persons2);

//18. Создать класс Car2 с полями brand, year.
//Сортировать по году выпуска.

        System.out.println("Task 18: ");
        List<Car2> cars = new ArrayList<>();
        cars.add(new Car2("Toyota", 2015));
        cars.add(new Car2("BMW", 2021));
        cars.add(new Car2("Ford", 2018));
        Collections.sort(cars);
        System.out.println(cars);

//19. Создать класс Student1 с полем averageGrade.
//Сортировать по баллу (по возрастанию).

        System.out.println("Task 19: ");
        List<Student1> students1 = new ArrayList<>();
        students1.add(new Student1(8.23));
        students1.add(new Student1(7.48));
        students1.add(new Student1(9.31));
        Collections.sort(students1);
        System.out.println(students1);

//20. Создать класс City с полем population.
//Сортировать по населению.

        System.out.println("Task 20: ");
        List<City> cities = new ArrayList<>();
        cities.add(new City(80000));
        cities.add(new City(60000));
        cities.add(new City(200000));
        Collections.sort(cities);
        System.out.println(cities);

//Задачи на компаратор (Comparator)

//21. Создать класс Movie с полями title, rating, year.
//Сортировать по рейтингу (убывание).

        System.out.println("Task 21: ");
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Matrix", 8.5, 1999));
        movies.add(new Movie("Die hard", 8, 1988));
        movies.add(new Movie("Pulp Fiction", 8.7, 1994));
        Collections.sort(movies, new MovieComparator());
        System.out.println(movies);

//22. Создать класс Employee1 с полями name, salary.
//Сортировать по зарплате, если равны — по имени.

        System.out.println("Task 22: ");
        List<Employee1> employees1 = new ArrayList<>();
        employees1.add(new Employee1("Daria", 1789));
        employees1.add(new Employee1("Evgeniy", 1789));
        employees1.add(new Employee1("Ivan", 2134));
        Collections.sort(employees1, new Employee1Comparator());
        System.out.println(employees1);

//23. Создать класс Product с полями name, price.
//Сортировать по цене (возрастание).

        System.out.println("Task 23: ");
        List<Product> products = new ArrayList<>();
        products.add(new Product("Potato", 2.50));
        products.add(new Product("Carrot", 2.20));
        products.add(new Product("Garlic", 1.80));
        Collections.sort(products, new ProductComparator());
        System.out.println(products);

//24. Создать класс Song с полем duration.
//Сортировать по длительности.

        System.out.println("Task 24: ");
        List<Song> songs = new ArrayList<>();
        songs.add(new Song(3.24));
        songs.add(new Song(2.21));
        songs.add(new Song(2.57));
        Collections.sort(songs, new SongComparator());
        System.out.println(songs);

//25. Создать класс Laptop с полями brand, ram, price.
//Сортировать по цене, затем по RAM.

        System.out.println("Task 25: ");
        List<Laptop> laptops = new ArrayList<>();
        laptops.add(new Laptop("Asus", 16, 2193));
        laptops.add(new Laptop("Lenovo", 8, 2193));
        laptops.add(new Laptop("Xiaomi", 4, 1745));
        Collections.sort(laptops, new LaptopComparator());
        System.out.println(laptops);
    }
}*/

//Пример работы с массивами

/*import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3};

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        int idx = Arrays.binarySearch(arr, 8);
        System.out.println(idx);

        int[] copy = Arrays.copyOfRange(arr, 2, 5);
        System.out.println(Arrays.toString(copy));

        int[] newMass = new int[5];
        Arrays.fill(newMass, 0);
        System.out.println(Arrays.toString(newMass));
    }
}*/



// Задачи на массивы (Arrays)

/*import java.util.*;
public class Main {
    public static void main(String[] args) {

//1. Создай массив целых чисел и отсортируй его с помощью Arrays.sort().

        System.out.println("Task 1: ");
        int[] testArray1 = {9, 5, 3, 7, 1};
        Arrays.sort(testArray1);
        System.out.println(Arrays.toString(testArray1));

//2. Реализуй поиск элемента в массиве с помощью Arrays.binarySearch().

        System.out.println("Task 2: ");
        int[] testArray2 = {9, 5, 3, 7, 1};
        System.out.println(Arrays.binarySearch(testArray2, 3));

//3. Сравни два массива целых чисел методом Arrays.equals().

        System.out.println("Task 3: ");
        int[] testArray3 = {9, 5, 3, 7, 1};
        int[] testArray3_1 = {1, 3, 5, 7, 9};
        System.out.println(Arrays.equals(testArray3, testArray3_1));

//4. Создай массив строк и выведи его с помощью Arrays.toString().

        System.out.println("Test 4: ");
        String[] testArray4 = {"One", "two", "three", "four"};
        System.out.println(Arrays.toString(testArray4));

//5. Создай двумерный массив и выведи его через Arrays.deepToString().

        System.out.println("Test 5: ");
        int[][] testArray5 = {{1, 3, 5, 7, 9}, {2, 4, 6, 8, 10}};
        System.out.println(Arrays.deepToString(testArray5));

//6.Скопируй массив целых чисел в новый массив длиной 10 (Arrays.copyOf).

        System.out.println("Test 6: ");
        int[] testArray6 = Arrays.copyOf(testArray1, 10);
        System.out.println(Arrays.toString(testArray6));

//7. Вырежи подмассив из существующего массива (Arrays.copyOfRange).

        System.out.println("Test 7: ");
        int[] testArray7 = Arrays.copyOfRange(testArray1, 0, 3);
        System.out.println(Arrays.toString(testArray7));

//8. Заполни массив одинаковым значением (Arrays.fill).

        System.out.println("Test 8: ");
        int[] testArray8 = new int[5];
        Arrays.fill(testArray8, 0);
        System.out.println(Arrays.toString(testArray8));

//9. Создай массив чисел и отсортируй его только частично (Arrays.sort(arr, from, to)).

        System.out.println("Test 9: ");
        int[] testArray9 = {9, 5, 3, 7, 1};
        Arrays.sort(testArray9, 0, 2);
        System.out.println(Arrays.toString(testArray9));

//10. Создай массив строк и отсортируй его в обратном порядке.

        System.out.println("Test 10: ");
        String[] testArray10 = {"A", "B", "C", "D"};
        Arrays.sort(testArray10, Collections.reverseOrder());
        System.out.println(Arrays.toString(testArray10));

//Задачи на коллекции (Collections)

//11. Создай список целых чисел и отсортируй его с помощью Collections.sort().

        System.out.println("Task 11: ");
        List<Integer> integers = new ArrayList<>();
        integers.add(0);
        integers.add(-1);
        integers.add(1);
        Collections.sort(integers);
        System.out.println(integers);

//12. Создай список строк и перемешай его (Collections.shuffle).

        System.out.println("Task 12: ");
        List<String> strings = new ArrayList<>();
        strings.add("One");
        strings.add("Two");
        strings.add("Three");
        Collections.shuffle(strings);
        System.out.println(strings);

//13. Создай список строк и разверни его (Collections.reverse).

        System.out.println("Task 13: ");
        List<String> strings1 = new ArrayList<>();
        strings1.add("One");
        strings1.add("Two");
        strings1.add("Three");
        Collections.reverse(strings1);
        System.out.println(strings1);

//14. Создай список чисел и найди максимальное и минимальное значение (Collections.max, Collections.min).

        System.out.println("Task 14: ");
        List<Integer> integers2 = new ArrayList<>();
        integers2.add(5);
        integers2.add(0);
        integers2.add(10);
        System.out.println(Collections.max(integers2));
        System.out.println(Collections.min(integers2));

//15. Создай список чисел и найди, сколько раз встречается число 5 (Collections.frequency).

        System.out.println("Task 15: ");
        List<Integer> integers3 = new ArrayList<>();
        integers3.add(5);
        integers3.add(0);
        integers3.add(5);
        System.out.println(Collections.frequency(integers3, 5));

//16. Создай список строк и замени все вхождения "Java" на "Kotlin" (Collections.replaceAll).

        System.out.println("Task 16: ");
        List<String> strings2 = new ArrayList<>();
        strings2.add("Java");
        strings2.add("Python");
        strings2.add("Java");
        Collections.replaceAll(strings2, "Java", "Kotlin");
        for (int j = 0; j < strings2.size(); j++){
            System.out.print(strings2.get(j) + " ");
        }
        System.out.println();

//17. Создай список чисел и сделай его неизменяемым (Collections.unmodifiableList).

        System.out.println("Task 17: ");
        List<Integer> integers4 = new ArrayList<>();
        integers4.add(0);
        integers4.add(1);
        integers4.add(2);
        System.out.println(Collections.unmodifiableList(integers4));
        System.out.println(Collections.replaceAll(integers4, 0, 3));

//18. Создай список строк и отсортируй его с использованием собственного Comparator.

        System.out.println("Task 18: ");
        List<String> strings3 = new ArrayList<>();
        strings3.add("C");
        strings3.add("BB");
        strings3.add("AAA");

        Comparator<String> strings3Comparator = new Comparator<>() {
            @Override
            public int compare(String o1, String o2) {
                return Integer.compare(o2.length(), o1.length());
            }
        };

        Collections.sort(strings3, strings3Comparator);
        System.out.println(strings3);

//19. Создай список студентов (Student2), добавь их в ArrayList и отсортируй сначала по имени, потом по возрасту.

        System.out.println("Task 19: ");
        List<Student2> students2 = new ArrayList<>();
        students2.add(new Student2("Sara", 21));
        students2.add(new Student2("James", 20));
        students2.add(new Student2("Sara", 19));
        Collections.sort(students2, new Student2Comparator());
        System.out.println(students2);

//20. Создай список чисел, перемешай его и выведи первые 3 элемента.

        System.out.println("Task 20: ");
        List<Integer> integerList = new ArrayList<>();
        integerList.add(7);
        integerList.add(3);
        integerList.add(-1);
        integerList.add(4);
        integerList.add(0);
        Collections.shuffle(integerList);
        for (int i = 0; i < Math.min(3, integerList.size()); i++){
            System.out.println(integerList.get(i));
        }
    }
}*/



//Работа со строками (Strings)
/*import java.util.*;
public class Main {
    public static void main(String[] args){

        String s1 = "Hello";
        String s2 = new String("Hello");
        System.out.println("Сравнение ссылок на объекты s1 и s2:");
        System.out.println(s1 == s2);*/

/*Что происходит:

s1 = "Hello";
Строковый литерал попадает в String Pool (специальная область памяти, где хранятся уникальные строки).

s2 = new String("Hello");
Конструктор new String(...) всегда создаёт новый объект в куче, даже если такая строка уже есть в пуле.

s1 == s2
Это сравнение ссылок на объекты.

s1 → объект в String Pool

s2 → новый объект в куче
Адреса разные → результат false.*/
/*
        System.out.println("Сравнение строк s1 и s2:");
        System.out.println(s1.equals(s2));
        System.out.println("Сравнение хешкодов строк  s1 и s2:");
        System.out.println(s1.hashCode() == s2.hashCode());
        System.out.println("Сравнение строк s1 и s2 лексикографически:");
        System.out.println(s1.compareTo(s2));
        String s3 = "Java is powerful";
        System.out.println("Последнее вхождение символа а в строке:");
        System.out.println(s3.lastIndexOf("a"));
        System.out.println("Проверка есть ли объект Java в строке:");
        System.out.println(s3.contains("Java"));
        System.out.println("Вывод определённой части строки:");
        System.out.println(s3.substring(0, 7));
        System.out.println("Вывод изменённой строки на экран:");
        System.out.println(s3.replace("Java", "C++"));
        System.out.println(s3);
        System.out.println("Замена оригинальной строки на ихменённую:");
        s3 = s3.replace("Java", "C++");
        System.out.println("Вывод изменённой строки на экран:");
        System.out.println(s3);
        String s4 = "Jhava his powHhrRhulRRRR h  hhh";
        System.out.println("Перевод всей строки в нижний регистр:");
        System.out.println(s4.toLowerCase());
        System.out.println("Перевод всей строки в верхний регистр:");
        System.out.println(s4.toUpperCase());
        String phone = "123-456-7890";
        System.out.println("Определяем, соответствует ли строка заданному регулярному выражению:");
        System.out.println(phone.matches("\\d{3}-\\d{3}-\\d{4}"));//true
        String replaced = phone.replaceAll("\\d", "*");
        System.out.println(replaced);//***-***-****
        String text = "apple,banana,orange";
        System.out.println("Разбиваем строку на массив подстрок:");
        String[] fruits = text.split(",");
        System.out.println(Arrays.toString(fruits));
    }
}*/



import java.util.*;
public class Main {
    public static void main(String[] args) {
        String string = "Hello, World!";
        System.out.println("Task 1:");
        System.out.println(string.length());
        System.out.println("Task 2:");
        System.out.println(string.charAt(0));
        System.out.println(string.charAt(12));
        System.out.println("Task 3:");
        System.out.println(string.contains("Java"));
        System.out.println("Task 4:");
        System.out.println(string.endsWith("end"));
        System.out.println("Task 5:");
        System.out.println(string.toLowerCase());
        System.out.println(string.toUpperCase());
        System.out.println("Task 6:");
        String string1 = "abracadabra";
        System.out.println(string1.indexOf('a'));
        System.out.println(string1.lastIndexOf('a'));
        System.out.println("Task 7:");
        int start = 2;
        int end = 6;
        char[] buf = new char[end - start];
        string1.getChars(start, end, buf, 0);
        System.out.println(buf);
        System.out.println("Task 8:");
        System.out.println(string1.contains("test"));
        System.out.println("Task 9:");
        String string2 = " Java is very good! ";
        String newString2 = string2.replace(" ", "");
        System.out.println(newString2);
        System.out.println("Task 10:");
        String string3 = "One, Two, Three, Four";
        String newString3 = string3.replace(',', '.');
        System.out.println(newString3);
        System.out.println("Task 11:");
        String string4 = "Test string";
        char[] newString4 = string4.toCharArray();
        for (int i = 0; i < newString4.length; i++){
            System.out.println(newString4[i]);
        }
        System.out.println("Test 12:");
        int count = 0;
        for (int i = 0; i < string1.length(); i++){
            if (string1.charAt(i) == 'a'){
                count++;
            }
        }
        System.out.println("Count of a is " + count);
        System.out.println("Task 13:");
        String string5 = "Java";
        char[] newString5 = string5.toCharArray();
        for (int i = 0; i < newString5.length / 2; i++) {
            char temp = newString5[i];
            newString5[i] = newString5[newString5.length - i - 1];
            newString5[newString5.length - i - 1] = temp;
        }
        String reversedString = new String(newString5);
        System.out.println(reversedString);
        System.out.println("Task 14:");
        String string6 = "Tenet";
        String newString6 = string6.toLowerCase();
        for (int i = 0; i < newString6.length() / 2; i++){
            if (newString6.charAt(i) != newString6.charAt(newString6.length() - i - 1)){
                System.out.println("False");
            }
        }
        System.out.println("True");
        System.out.println("Task 15:");
        String text = "One Two Three Four"; // Пример строки
        int count1 = 0;
        for (int i = 0; i < text.length(); i++) {
        if (Character.isWhitespace(text.charAt(i))) {
            count1++;
        }
      }
        System.out.println(count1 + 1);
        System.out.println("Task 16:");
        String string7 = "abc123";
        StringBuilder newString7 = new StringBuilder();
        for (int i = 0; i < string7.length(); i++) {
            char c = string7.charAt(i);
            if (!Character.isDigit(c)) {
                newString7.append(c);
            }
        }
        System.out.println(newString7);
        System.out.println("Task 17:");
        String string8 = "Java is very good";
        StringBuilder newString8 = new StringBuilder();
        String[] words = string8.split(" ");
        for (String word : words) {
            newString8.append(word);
            newString8.append("!");
            newString8.append(" ");
        }
        System.out.println(newString8);
        System.out.println("Task 18");
        String string9 = "Java   java   java";
        String newString9 = String.join(" ", "Java", "java", "java");
        System.out.println(newString9);
        System.out.println("Task 19:");
        String email = "azaza@mail.ru";
        if (email == null || !email.contains("@")){
            System.out.println("False");
        }
        else System.out.println("True");
        System.out.println("Task 20:");
        List <Integer> numbers = new ArrayList<>();
        String string10 = "Цена: 150$, скидка: 20%";
        for (int i = 0; i < string10.length(); i++){
            if (Character.isDigit(string10.charAt(i))){
                numbers.add(string10.charAt(i) - '0');
            }
        }
        System.out.println(numbers);
    }
}