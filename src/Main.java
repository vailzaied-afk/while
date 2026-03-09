import java.io.BufferedReader;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        int firstFriday = 6;
        for (int i = firstFriday; i <= 31; i += 7) {
            System.out.println("Сегодня пятница, <" + i + ">-е число. Необходимо подготовить отчет");

        }
        System.out.println("Задание 2");

        int start = 0;
        int distance = 42195;
        do {
            int finish = distance - start;
            System.out.println("Держитесь! Осталось " + finish + " метров.");
            start += 500;
        } while (start < distance);

        System.out.println("Осталось 0 метров. Забег завершен!");

        for (int i = distance; i >= 0; i -= 500) {
            System.out.println("Держитесь! Осталось " + i + " метров.");
        }
        System.out.println("Осталось 0 метров. Забег завершен!");

        System.out.println("Задание 3");
        int sum = 1550;
        int day = 1;


        while (true) {

            if (day % 5 == 0) {
                day++;
                System.out.println("Бесплатный день");
                continue;
            }
            sum -= 100;
            System.out.println("День " + day + ": Списание 100. Остаток " + sum);

            day++;
            if (sum <= 100) {
                System.out.println("Пополните счет");
                break;
            }

        }
        int days = 1;

        for (int i = 1550; i >= 100; ) {

            if (days % 5 == 0) {
                System.out.println("День " + days + ": Бесплатный день. Остаток " + i);
            } else {
                i -= 100;
                System.out.println("День " + days + ": Списание 100. Остаток " + i);
            }
            days++;
        }
        System.out.println("Пополните счет");

        System.out.println("Задание 4");
        int month = 0;
        int total = 0;

        while (total < 12_000_000) {
            month++;
            total += 15000;

            if (month % 6 == 0) {
                total = (int) (total * 1.07);
                System.out.println("Месяц " + month + ": Пополнение с процентами! Сумма: " + total);
            } else {
                System.out.println("Месяц " + month + ": Пополнение. Сумма: " + total);
            }
        }
        System.out.println("Цель достигнута на " + month + "-й месяц!");

        System.out.println("Задание 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100) {
            minute++;

            if (minute % 10 == 0) {
                overheats++;
                if (overheats > 3) {
                    System.out.println("КРИТИЧЕСКИЙ ПЕРЕГРЕВ! Зарядка прервана в целях безопасности.");
                    break;
                }
                System.out.println("Минута " + minute + ": Пауза из-за перегрева #" + overheats);
                continue;
            }

            charge += 2;
            System.out.println("Минута " + minute + ": Заряд: " + Math.min(charge, 100) + "%");
        }


        System.out.println("Зарядка завершена! Итого минут: " + minute);


    }
}
