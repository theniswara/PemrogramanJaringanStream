import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.util.Scanner;

public class AppendStreamWriter {
    public static void main(String[] args) {
        try {
            BufferedOutputStream outputStream = new BufferedOutputStream(
                new FileOutputStream("praktek2.txt", true)
            );
            Scanner scanner = new Scanner(System.in);
            System.out.println("Masukkan kalimat =");
            String userInput = scanner.nextLine();
            outputStream.write(("\n" + userInput).getBytes());
            outputStream.flush();
            outputStream.close();
            System.out.println("Pengiriman Data Berhasil");
        } catch (Exception ex) {
            System.err.println("Pengiriman Data Tidak Berhasil");
        }
    }
}
