public class Main {
    private static String winner = "Ничья";

    public static void main(String[] args) throws InterruptedException {
        // Создаем два потока
        Thread chicken = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    Thread.sleep(100); // Задержка
                    System.out.println("Курица");
                    winner = "Курица";
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread egg = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    Thread.sleep(100); // Задержка
                    System.out.println("Яйцо");
                    winner = "Яйцо";
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Запускаем потоки
        chicken.start();
        egg.start();

        // Ждем завершения обоих потоков
        chicken.join();
        egg.join();

        // Выводим победителя
        System.out.println("\nПобедитель: \uD83C\uDFC6 " + winner);
    }
}