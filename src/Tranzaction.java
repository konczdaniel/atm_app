import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Tranzaction implements InterfaceTranzaction {
    private String tip;
    private double suma;
    private LocalDateTime data;

    public Tranzaction(String tip, double suma) {
        this.tip = tip;
        this.suma = suma;
        this.data = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return data.format(formatter) + " - " + tip + ": " + suma + " lei";
    }
}
