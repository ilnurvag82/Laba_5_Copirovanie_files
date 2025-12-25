import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Copifiles {
    public static long synchroneCopy() throws IOException {
        long startTime = System.nanoTime();

        Path shmeguli = Paths.get("shmeguli.txt");
        Path shmeguli1 = Paths.get("shmeguli_sync1.txt");
        Path shmeguli2 = Paths.get("shmeguli_sync2.txt");

        Files.copy(shmeguli, shmeguli1, StandardCopyOption.REPLACE_EXISTING);

        Files.copy(shmeguli, shmeguli2, StandardCopyOption.REPLACE_EXISTING);

        long time = System.nanoTime() - startTime;
        System.out.println("Файл скопирован синхронно");
        return time;
    }

    public static long parallelCopy() throws InterruptedException {
        long startTime = System.nanoTime();

        Thread thread1 = new Thread(() -> {
            try {
                Files.copy(Paths.get("shmeguli.txt"),
                        Paths.get("dest_thread1.txt"),
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                Files.copy(Paths.get("shmeguli.txt"),
                        Paths.get("dest_thread2.txt"),
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        return System.nanoTime() - startTime;
    }

    public static void createTestFile() throws IOException {
        StringBuilder content = new StringBuilder();

        for (int i = 0; i < 10_000; i++) {
            content.append("Строка ").append(i)
                    .append(": шмегулёк\n");
        }

        Files.writeString(Paths.get("shmeguli.txt"), content.toString());

        System.out.println("Тестовый файл создан");
        System.out.println("Размер shmeguli.txt: " + Files.size(Paths.get("shmeguli.txt")) + " байт");
    }
}