import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

class DuplicateFile {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.println("=== Menyalin File ===");
        System.out.print("Masukkan nama file sumber: ");
        String sourcePath = inputScanner.nextLine();

        System.out.print("Masukkan nama file tujuan: ");
        String destPath = inputScanner.nextLine();

        try (
                BufferedInputStream reader = new BufferedInputStream(new FileInputStream(sourcePath));
                BufferedOutputStream writer = new BufferedOutputStream(new FileOutputStream(destPath))) {
            int byteData;

            while ((byteData = reader.read()) != -1) {
                writer.write(byteData);
            }

            System.out.println("File berhasil disalin!");
        } catch (IOException ex) {
            System.out.println("Terjadi error: " + ex.getMessage());
        }
    }
}
