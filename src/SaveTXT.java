import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SaveTXT implements InterfaceSave {
    @Override
    public void salveazaTranzactie(Tranzaction t, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(t.toString());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
