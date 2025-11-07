import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

abstract class Conta {
    private int numero; // número automático da conta
    private static int contador = 0;
    private Cliente titular; 
    private double saldo;
    private Agencia agencia;
    private List<String> extrato; // Lista para armazenar as transações
    private String senha; // Senha para acesso
    
    // Construtor sem parâmetro
    public Conta() {
        contador++;
        this.numero = contador;
        this.extrato = new ArrayList<>();
        this.senha = "admin"; // Senha padrão
    }

    // Construtor com parâmetros
    public Conta(Cliente titular, double saldoInicial, Agencia agencia) {
        this(); // gera o número automaticamente
        this.titular = titular;
        this.saldo = saldoInicial;
        this.agencia = agencia;
        // Registra o saldo inicial no extrato
        registrarTransacao("Saldo inicial: R$" + saldoInicial);
    }

    // Getters e Setters
    public int getNumero() { return numero; }
    public Cliente getTitular() { return titular; }
    public void setTitular(Cliente titular){ this.titular = titular; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo){ this.saldo = saldo; }
    public Agencia getAgencia() { return agencia; }
    public void setAgencia(Agencia agencia){ this.agencia = agencia; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public static int getContador() { return contador; }

    // MÉTODO PARA VERIFICAR SENHA
    public boolean verificarSenha(String senhaDigitada) {
        return this.senha.equals(senhaDigitada);
    }

    // MÉTODO PARA REGISTRAR TRANSAÇÕES NO EXTRATO
    private void registrarTransacao(String transacao) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        extrato.add(timestamp + " - " + transacao);
    }

    // MÉTODO PARA IMPRIMIR EXTRATO
    public void imprimirExtrato() {
        StringBuilder extratoStr = new StringBuilder();
        extratoStr.append("=== EXTRATO BANCÁRIO - BANCO TIO PATINHAS ===\n");
        extratoStr.append("Agência: ").append(agencia.getCodigo()).append("\n");
        extratoStr.append("Conta: ").append(numero).append("\n");
        extratoStr.append("Titular: ").append(titular.getNome()).append("\n");
        extratoStr.append("Tipo: ").append(this instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança").append("\n");
        extratoStr.append("\n--- MOVIMENTAÇÃO ---\n");
        
        if (extrato.isEmpty()) {
            extratoStr.append("Nenhuma movimentação registrada.\n");
        } else {
            for (String transacao : extrato) {
                extratoStr.append(transacao).append("\n");
            }
        }
        
        extratoStr.append("----------------------\n");
        extratoStr.append("TOTAL FINAL: R$ ").append(String.format("%.2f", saldo)).append("\n");
        extratoStr.append("=====================\n");
        
        JOptionPane.showMessageDialog(null, extratoStr.toString(), "Extrato Bancário", JOptionPane.INFORMATION_MESSAGE);
    }

    // MÉTODOS CONCRETOS
    public void sacar(double valor) {
        String tipoConta = this instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            String transacao = "Saque: R$" + String.format("%.2f", valor) + " | Novo saldo: R$" + String.format("%.2f", saldo);
            String mensagem = "Agência: " + agencia.getCodigo() + 
                            " | Cliente: " + titular.getNome() + 
                            " | " + tipoConta + "\n" + transacao;
            JOptionPane.showMessageDialog(null, mensagem, "Operação de Saque - " + tipoConta, JOptionPane.INFORMATION_MESSAGE);
            registrarTransacao(transacao);
        } else {
            JOptionPane.showMessageDialog(null, "Valor inválido ou saldo insuficiente!", "Erro no Saque", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MÉTODO DE DEPOSITO
    public void depositar(double valor) {
        String tipoConta = this instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        if (valor > 0) {
            saldo += valor;
            String transacao = "Depósito: R$" + String.format("%.2f", valor) + " | Saldo atualizado: R$" + String.format("%.2f", saldo);
            String mensagem = "Agência: " + agencia.getCodigo() + 
                            " | Cliente: " + titular.getNome() + 
                            " | " + tipoConta + "\n" + transacao;
            JOptionPane.showMessageDialog(null, mensagem, "Operação de Depósito - " + tipoConta, JOptionPane.INFORMATION_MESSAGE);
            registrarTransacao(transacao);
        } else {
            JOptionPane.showMessageDialog(null, "Valor de depósito inválido!", "Erro no Depósito", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MÉTODO PARA CONSULTAR O SALDO
    public void consultarSaldo() {
        String tipoConta = this instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        String mensagem = "Tipo: " + tipoConta + 
                         "\nNúmero: " + numero + 
                         "\nTitular: " + titular.getNome() + 
                         "\nSaldo: R$ " + String.format("%.2f", saldo);
        JOptionPane.showMessageDialog(null, mensagem, "Consulta de Saldo - " + tipoConta, JOptionPane.INFORMATION_MESSAGE);
    }

    // Recarga sempre pede o número do celular
    public void recarga(String telefone, double valorRecarga) {
        String tipoConta = this instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        if (valorRecarga > 0 && valorRecarga <= saldo) {
            saldo -= valorRecarga;
            String transacao = "Recarga celular " + telefone + ": R$" + String.format("%.2f", valorRecarga) + " | Saldo atualizado: R$" + String.format("%.2f", saldo);
            JOptionPane.showMessageDialog(null, transacao, "Recarga de Celular - " + tipoConta, JOptionPane.INFORMATION_MESSAGE);
            registrarTransacao(transacao);
        } else {
            JOptionPane.showMessageDialog(null, "Saldo insuficiente ou valor inválido!", "Erro na Recarga", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MÉTODO ABSTRATO - deve ser implementado pelas subclasses
    public abstract void tipo();

    // Recarga padrão R$20, usuário digita o número
    public void recarga(String telefone) {
        recarga(telefone, 20.0);
    }

    // MÉTODO PARA TRANFERÊNCIA NORMAL
    public void transferir(Conta destino, double valor) {
        String tipoContaOrigem = this instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        String tipoContaDestino = destino instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        
        if (valor > 0 && saldo >= valor) {
            this.sacar(valor);
            destino.depositar(valor);
            String transacao = "Transferência para conta " + destino.getNumero() + " (" + tipoContaDestino + "): R$" + String.format("%.2f", valor);
            registrarTransacao(transacao);
            JOptionPane.showMessageDialog(null, 
                "Transferência realizada com sucesso!\n" +
                "De: " + this.getTitular().getNome() + " (" + tipoContaOrigem + ")\n" +
                "Para: " + destino.getTitular().getNome() + " (" + tipoContaDestino + ")\n" +
                "Valor: R$ " + String.format("%.2f", valor),
                "Transferência - " + tipoContaOrigem, JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Transferência inválida! Verifique o valor ou saldo.", "Erro na Transferência", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MÉTODO PARA TRANSFERIR PIX
    public boolean transferirPix(double valor, Conta destino, Pix sistemaPix) {
        String tipoContaOrigem = this instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        String tipoContaDestino = destino instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança";
        
        if (valor <= 0 || valor > saldo) {
            JOptionPane.showMessageDialog(null, "PIX não realizado! Verifique o valor ou saldo.", "Erro no PIX", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        this.sacar(valor);
        destino.depositar(valor);
        String transacao = "PIX para " + destino.getTitular().getNome() + " (" + tipoContaDestino + "): R$" + String.format("%.2f", valor);
        registrarTransacao(transacao);
        
        transacaopix transacaoPix = new transacaopix(this, destino, valor);
        transacaoPix.exibirComprovante();
        return true;
    }
}