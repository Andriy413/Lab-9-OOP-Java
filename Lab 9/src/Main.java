import java.util.Random;

class MyThread extends Thread {
    private int[] arr;
    private int size;
    private int a, b;

    public MyThread(int size, int a, int b, String name) {
        super(name);
        this.size = size;
        this.a = a;
        this.b = b;
        this.arr = new int[size];
    }

    @Override
    public void run() {
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = a + rand.nextInt(b - a + 1);
        }

        // синхронізований вивід щоб потоки не плутались
        synchronized(System.out) {
            System.out.println("────────────────────────────────────────────");
            System.out.println(getName() + " створив масив:");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
                if ((i + 1) % 10 == 0) System.out.println();
            }
            System.out.println("\n────────────────────────────────────────────\n");
        }
    }

    public int[] getArray() {
        return arr;
    }
}

public class Main {
    public static void main(String[] args) {
        int N = 18;
        int M = 5;
        int a = 20;
        int b = 30; 

        MyThread[] threads = new MyThread[M];

        System.out.println("=== Початок роботи потоків ===\n");

        for (int i = 0; i < M; i++) {
            threads[i] = new MyThread(N, a, b, "Потік-" + (i + 1));
            threads[i].start();
        }

        for (int i = 0; i < M; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int[] all = new int[N * M];
        int index = 0;
        for (int i = 0; i < M; i++) {
            int[] temp = threads[i].getArray();
            for (int v : temp) {
                all[index++] = v;
            }
        }

        synchronized(System.out) {
            System.out.println("=== Об'єднаний масив (" + all.length + " елементів) ===");
            for (int i = 0; i < all.length; i++) {
                System.out.printf("%3d ", all[i]);
                if ((i + 1) % 20 == 0) System.out.println();
            }
            System.out.println("\n=== Кінець роботи програми ===");
        }
    }
}
