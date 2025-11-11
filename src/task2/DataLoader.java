package task2;

import java.util.concurrent.CountDownLatch;

public class DataLoader {

    private static final String[] SOURCES = {"База данных", "Конфигурация", "Кэш", "API"};

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(SOURCES.length);

        for (String source : SOURCES) {
            new Thread(() -> load(source, latch)).start();
        }

        System.out.println("Главный поток: Ожидание завершения всех загрузок...");
        latch.await();
        System.out.println("Главный поток: Все данные загружены! Приложение запущено");
    }

    private static void load(String name, CountDownLatch latch) {
        try {
            System.out.println(name + ": Начинается загрузка...");
            Thread.sleep((long) (1000 + Math.random() * 3000));
            System.out.println(name + ": Загрузка завершена!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            latch.countDown();
        }
    }
}
