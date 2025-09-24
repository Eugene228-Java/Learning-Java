// Задача 14 Создать класс BankAccount с приватным полем balance. Добавь методы deposit(), withdraw(), getBalance().

 public class BankAccount {
    private double balance = 1000;
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Пополнено: " + amount + ". Новый баланс: " + balance);
        } else {
            System.out.println("Сумма пополнения должна быть положительной!");
        }
    }
    public double getBalance() {
        return balance;
    }
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма снятия должна быть положительной!");
        } else if (amount > balance) {
            System.out.println("Недостаточно средств!");
        } else {
            balance -= amount;
            System.out.println("Снято: " + amount + ". Новый баланс: " + balance);
        }
    }
}