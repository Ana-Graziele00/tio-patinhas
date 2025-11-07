import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class transacaopix {
    private Conta origem;
    private Conta destino;
    private double valor;
    
    public transacaopix(Conta origem, Conta destino, double valor) {
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
    }
    
    //MÉTODO DO COMPROVANTE
    public void exibirComprovante() {
        String comprovante = "=== COMPROVANTE PIX ===\n" +
                           "Data/Hora: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + "\n" +
                           "De: " + origem.getTitular().getNome() + "\n" +
                           "Para: " + destino.getTitular().getNome() + "\n" +
                           "Valor: R$ " + valor + "\n" +
                           "======================";
        
        JOptionPane.showMessageDialog(null, comprovante, "Comprovante PIX", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // GETTERS
    public Conta getOrigem() { return origem; }
    public Conta getDestino() { return destino; }
    public double getValor() { return valor; }
}