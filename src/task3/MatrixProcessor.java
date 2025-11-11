package task3;

import java.util.concurrent.CyclicBarrier;

public class MatrixProcessor {

    private static final int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {10, 11, 12},
            {13, 14, 15},
            {16, 17, 18},
            {19, 20, 21},
            {22, 23, 24},
            {25, 26, 27}
    };

    public static void main(String[] args) {

        System.out.println("Начальная матрица:");
        printMatrix();
        System.out.println();

        CyclicBarrier barrier = new CyclicBarrier(3, new Runnable() {
            int stage = 1;

            @Override
            public void run() {
                System.out.println("=== Этап " + stage + " завершён ===");
                System.out.println("Матрица после этапа " + stage + ":");
                printMatrix();
                stage++;
                System.out.println();
            }
        });

        new Thread(new Worker(0, 2, barrier, 1)).start();
        new Thread(new Worker(3, 5, barrier, 2)).start();
        new Thread(new Worker(6, 8, barrier, 3)).start();
    }

    private static class Worker implements Runnable {
        private final int start;
        private final int end;
        private final CyclicBarrier barrier;
        private final int id;

        Worker(int start, int end, CyclicBarrier barrier, int id) {
            this.start = start;
            this.end = end;
            this.barrier = barrier;
            this.id = id;
        }

        @Override
        public void run() {
            try {
                System.out.println("Поток-" + id + ": Выполняет этап 1 (строки " + start + "-" + end + ")");
                for (int i = start; i <= end; i++)
                    for (int j = 0; j < 3; j++)
                        matrix[i][j] *= 2;
                barrier.await();

                System.out.println("Поток-" + id + ": Выполняет этап 2 (строки " + start + "-" + end + ")");
                for (int i = start; i <= end; i++)
                    for (int j = 0; j < 3; j++)
                        matrix[i][j] += 10;
                barrier.await();

                System.out.println("Поток-" + id + ": Выполняет этап 3 (строки " + start + "-" + end + ")");
                for (int i = start; i <= end; i++)
                    for (int j = 0; j < 3; j++)
                        matrix[i][j] /= 3;
                barrier.await();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void printMatrix() {
        for (int[] row : matrix) {
            System.out.print("[");
            for (int j = 0; j < row.length; j++) {
                System.out.print(row[j]);
                if (j < row.length - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }
}
