public class Main {
    public static void main(String[] args) {
        // 1
        System.out.println("1");

        int firstFriday = 2;
        for (int d = 1; d <= 31; d++) {
            if ((d - firstFriday) % 7 == 0)
                System.out.println("Сегодня пятница, " + d + "-е число. Необходимо подготовить отчёт");
        }


        // 2
        System.out.println("\n2");

        int marathonDistance = 42_195;

        System.out.println("do-while version");
        int distance = 0, count = 0;
        do {
            distance += 500;
            count++;
            System.out.println("("+count+")" + " Держитесь! Осталось " + (marathonDistance - distance) + " метров");
        } while (distance + 500 < marathonDistance);

        System.out.println("for version");
        distance = 0; count = 0;
        for (distance = 0; distance < marathonDistance; distance += 500) {
            count++;
            System.out.println("("+count+")" + " Держитесь! Осталось " + (marathonDistance - distance) + " метров");
        }


        // 3
        System.out.println("\n3");

        int day = 0, budget = 1100;
        System.out.println("Бюджет: " + budget);

        System.out.println("while version");
        while (budget >= 100) {
            day++;
            if (day % 5 == 0)
                continue;
            budget -= 100;
        }
        System.out.println("Количество дней: " + day);

        System.out.println("for version");
        day = 1; budget = 1100;
        for (day = 1; budget >= 100; day++) {
            if (day % 5 != 0)
                budget -= 100;
        }
        System.out.println("Количество дней: " + (day - 1));


        // 4
        System.out.println("\n4");
        int month = 0;
        float total = 0;
        while (true) {
            month++;
            total += 15_000;
            if (month % 6 == 0)
                total += (float) 0.07 * total;
            System.out.printf("Месяц: %d   Сумма: %, .2f\n", month, total);
            if (total >= 12_000_000)
                break;
        }

        // 5
        System.out.println("\n5");

        int charge = 20, minute = 0, overheats = 0;
        while (charge < 100) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                if (overheats == 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
                System.out.println("Перегрев устройства, зарядка остановлена на 2 минуты" + " charge = " + charge);
                minute += 2;
                continue;
            }
            charge += 2;
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}