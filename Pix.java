import java.util.HashMap;
import java.util.Map;

public class Pix {
    private Map<String, Conta> chavesPix;
    
    public Pix() {
        this.chavesPix = new HashMap<>();
    }
    
    //MÉTODO PARA CADASTRAR CHAVE PIXI
    public boolean cadastrarChave(String chave, Conta conta) {
        if (chavesPix.containsKey(chave)) {
            return false;
        }
        chavesPix.put(chave, conta);
        return true;
    }
    
    //MÉTODO PARA REMOVER PIXI
    public boolean removerChave(String chave) {
        if (chavesPix.containsKey(chave)) {
            chavesPix.remove(chave);
            return true;
        }
        return false;
    }
    
    //MÉTODO PARA CONSULTAR A CHAVE PIXI DO DESTINATÁRIO
    public Conta consultarChave(String chave) {
        return chavesPix.get(chave);
    }
}