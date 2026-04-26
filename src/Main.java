public class Main {
    public static void main(String[] args) {

        // Объявляем переменные для входных данных
        double initialBalance = 100.0;      // начальная сумма на счету (руб)
        double depositAmount = 1100.0;      // сумма пополнения (руб)
        double bonusThreshold = 1000.0;     // порог для начисления бонуса
        double bonusRate = 1.0;             // 1 рубль бонуса за каждые 100 руб
        double bonusStep = 100.0;           // шаг начисления бонуса (100 руб)

        double bonus = 0;                   // сумма бонуса
        double finalBalance;                // итоговая сумма на счету

        // Проверяем, превысила ли сумма пополнения порог
        if (depositAmount > bonusThreshold) {
            // Рассчитываем бонус: по 1 рублю за каждые ПОЛНЫЕ 100 рублей пополнения
            bonus = (int)(depositAmount / bonusStep) * bonusRate;
        }

        // Рассчитываем итоговую сумму на счету
        finalBalance = initialBalance + depositAmount + bonus;

        // Выводим результаты
        System.out.println("Начальный счет: " + initialBalance + " руб.");
        System.out.println("Пополнение: " + depositAmount + " руб.");
        System.out.println("Бонус: " + (int)bonus + " руб.");
        System.out.println("Итоговый счет: " + (int)finalBalance + " руб.");
    }
}