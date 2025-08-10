import java.io.*;


public class Main {
    public static void main(String[] args) {
        try {
            FileReadWriteExceptions();
        }catch (WriteException e){
            System.out.println("Ошибка записи: " + e.getMessage());
        }catch (ReadException e){
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }

    private static void FileReadWriteExceptions() throws WriteException, ReadException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\Users\\Marik123\\Downloads\\AstonHM3\\file.txt", false))){
            writer.write("Hello, World!\n");
        } catch (Exception e) {
            throw new WriteException(e.getMessage());
        }

        try(BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\Marik123\\Downloads\\AstonHM3\\file.txt"))) {
            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }

        } catch (Exception e) {
            throw new ReadException(e.getMessage());
        }
    }
}