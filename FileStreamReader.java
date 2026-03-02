import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class FileStreamReader {
    public static void main(String[] args) {
        try {
            BufferedInputStream inputStream = new BufferedInputStream(
                    new FileInputStream("praktek1.txt"));
            int byteData = inputStream.read();
            while (byteData != -1) {
                System.out.println((char) byteData);
                byteData = inputStream.read();
            }
            inputStream.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
