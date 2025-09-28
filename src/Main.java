class EggT extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Яйцо");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class ChickT extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Курица");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        EggT egg = new EggT();
        ChickT chicken = new ChickT();

        egg.start();
        chicken.start();

        try {
            egg.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (chicken.isAlive()) {
            try {
                chicken.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Спор окончен. Победила курица.");
        } else {
            System.out.println("Спор окончен. Победило яйцо");
        }
    }
}