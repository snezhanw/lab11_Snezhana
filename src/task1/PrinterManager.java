package task1;

import java.util.concurrent.Semaphore;
import java.util.Random;

public class PrinterManager {

    private static final int PRINTERS = 3;
    private static final Semaphore semaphore = new Semaphore(PRINTERS, true);

    public static void main(String[] args) {

        Random random = new Random();
        int employees = 5 + random.nextInt(6); // от 5 до 10

        System.out.println("Печатать хотят " + employees + " сотрудников.\n");

        for (int i = 1; i <= employees; i++) {
            int id = i;
            new Thread(() -> printDocument("Сотрудник-" + id)).start();
        }
    }

    private static void printDocument(String name) {
        try {
            System.out.println(name + ": Ожидает доступа к принтеру...");
            semaphore.acquire();
            System.out.println(name + ": Начинает печать...");
            Thread.sleep((long) (1000 + Math.random() * 2000));
            System.out.println(name + ": Завершил печать!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaphore.release();
            System.out.println(name + ": Освободил принтер.");
        }
    }
}
