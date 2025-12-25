public class Main {

    public static void main(String[] args) throws Exception {
        Copifiles.createTestFile();

        System.out.println("Синхронное копирование");
        long sequentialTime = Copifiles.synchroneCopy();

        System.out.println("Асинхронное копирование");
        long parallelTime = Copifiles.parallelCopy();

        System.out.println("Результаты");
        System.out.println("Синхронное копирование: " + sequentialTime + " нс");
        System.out.println("Асинхронное копирование: " + parallelTime + " нс");
        System.out.println("Разница: " + (sequentialTime - parallelTime) + " нс");
    }
}