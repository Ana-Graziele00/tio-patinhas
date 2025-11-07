import javax.swing.JOptionPane;

public class BancoTioPatinhas {

    // TRANSFORMANDO VARIÁVEIS EM ARRAYS COM 3 POSIÇÕES
    private static Agencia[] agencias = new Agencia[3];
    private static Cliente[] clientes = new Cliente[3];
    private static Conta[] contas = new Conta[3];
    private static Pix sistemaPix = new Pix();

    public static void main(String[] args) {
        inicializarDados();
        menuPrincipal();
    }

    // ASSOCIAÇÃO DOS OBJETOS SEGUNDO O ÍNDICE
    private static void inicializarDados(){
        for (int i = 0; i < 3; i++){
            agencias[i] = new Agencia(2000 + i);
        }

        // CRIAÇÃO DE CLIENTES 
        clientes[0] = new PessoaFisica("Sofia Oliveira", "111.222.333-44");
        clientes[1] = new PessoaJuridica("Beatriz Comércio Ltda", "11.222.333/0001-55");
        clientes[2] = new PessoaFisica("Carlos Santos", "444.555.666-77");

        // CRIAÇÃO DE CONTAS
        contas[0] = new ContaCorrente(clientes[0], 1200.0, agencias[0]);
        contas[1] = new ContaPoupanca(clientes[1], 680.0, agencias[1]);
        contas[2] = new ContaCorrente(clientes[2], 420.0, agencias[2]);

        // CADASTRO DE ALGUMAS CHAVES PIX (PRÉ DEFINIDAS)
        sistemaPix.cadastrarChave("111.222.333-44", contas[0]); // CPF
        sistemaPix.cadastrarChave("sofia.oliveira@email.com", contas[0]);
        sistemaPix.cadastrarChave("+5511977777777", contas[0]);

        sistemaPix.cadastrarChave("11.222.333/0001-55", contas[1]); // CNPJ
        sistemaPix.cadastrarChave("vendas@beatrizcomercio.com", contas[1]);

        sistemaPix.cadastrarChave("444.555.666-77", contas[2]); // CPF
        sistemaPix.cadastrarChave("carlos.santos@email.com", contas[2]);
        sistemaPix.cadastrarChave("+5511966666666", contas[2]);
    }

    private static void menuPrincipal(){
        int opcao;
        do{
            String[] opcoes = {"Acessar conta", "Sair do Sistema"};
            opcao = JOptionPane.showOptionDialog(null, 
                    "BANCO TIO PATINHAS\nSelecione uma operação:", 
                    "Banco Tio Patinhas", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.INFORMATION_MESSAGE, 
                    null, opcoes, opcoes[0]);

            switch (opcao){
                case 0:
                    acessarConta();
                    break;
                case 1:
                    JOptionPane.showMessageDialog(null, "Obrigado por usar o Banco Tio Patinhas");
                    return;
                default:
                    if (opcao == JOptionPane.CLOSED_OPTION) {
                        //VAI RETORNAR PARA O PG PRINCIPAL
                        opcao = -1; 
                    }
                    break;
            }
        } while (opcao != 1);
    }

    private static void acessarConta() {
        String indiceAgenciaStr = JOptionPane.showInputDialog(
            "Informações das Agências Disponíveis:\n" +
            "Agência 0: Código 2000\n" +
            "Agência 1: Código 2001\n" +
            "Agência 2: Código 2002\n\n" +
            "Digite o índice da agência (0, 1 ou 2):");
        
        if (indiceAgenciaStr == null) return;
        
        int indiceAgencia;
        try {
            indiceAgencia = Integer.parseInt(indiceAgenciaStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Índice inválido!");
            return;
        }

        // ACESSO DE QUALQUER CONTA PELO ÍNDICE
        if (indiceAgencia < 0 || indiceAgencia >= 3 || agencias[indiceAgencia] == null) {
            JOptionPane.showMessageDialog(null, "Agência não encontrada, tente novamente!");
            return;
        }

        String indiceContaStr = JOptionPane.showInputDialog(
            "Informações das Contas Cadastradas:\n" +
            "Conta 0: " + getTipoConta(0) + " - " + clientes[0].getNome() + "\n" +
            "Conta 1: " + getTipoConta(1) + " - " + clientes[1].getNome() + "\n" +
            "Conta 2: " + getTipoConta(2) + " - " + clientes[2].getNome() + "\n\n" +
            "Digite o índice da conta (0, 1 ou 2):");
        
        if (indiceContaStr == null) return;
        
        int indiceConta;
        try {
            indiceConta = Integer.parseInt(indiceContaStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Índice inválido!");
            return;
        }

        if (indiceConta < 0 || indiceConta >= 3 || contas[indiceConta] == null) {
            JOptionPane.showMessageDialog(null, "Conta não encontrada, tente novamente!");
            return;
        }

        Conta contaAtual = contas[indiceConta];

        if (contaAtual.getAgencia() != agencias[indiceAgencia]) {
            JOptionPane.showMessageDialog(null, "Essa conta não pertence à agência informada!");
            return;
        }

        // SOLICITAÇÃO DE SENHA COM TENTATIVAS
        boolean senhaCorreta = false;
        int tentativas = 0;
        final int MAX_TENTATIVAS = 3;

        while (!senhaCorreta && tentativas < MAX_TENTATIVAS) {
            String senhaDigitada = JOptionPane.showInputDialog(
                "Acessando: " + getTipoConta(indiceConta) + " - " + contaAtual.getTitular().getNome() + "\n" +
                "Digite a senha:\n" +
                "Tentativa " + (tentativas + 1) + " de " + MAX_TENTATIVAS);
            
            if (senhaDigitada == null) return; 

            if (contaAtual.verificarSenha(senhaDigitada)) {
                senhaCorreta = true;
            } else {
                tentativas++;
                if (tentativas < MAX_TENTATIVAS) {
                    JOptionPane.showMessageDialog(null, 
                        "Senha incorreta! Você tem mais " + (MAX_TENTATIVAS - tentativas) + " tentativa(s).");
                } else {
                    JOptionPane.showMessageDialog(null, 
                        "Número máximo de tentativas excedido! Acesso bloqueado.");
                    return;
                }
            }
        }

        JOptionPane.showMessageDialog(null, 
            "Acesso autorizado!\n" +
            "Agência: " + agencias[indiceAgencia].getCodigo() + "\n" +
            "Conta: " + indiceConta + " - " + contaAtual.getTitular().getNome() + "\n" +
            "Tipo: " + getTipoConta(indiceConta));
        menuConta(contaAtual);
    }

    // Método auxiliar para obter o tipo da conta
    private static String getTipoConta(int indice) {
        if (contas[indice] instanceof ContaCorrente) {
            return "Conta Corrente";
        } else if (contas[indice] instanceof ContaPoupanca) {
            return "Conta Poupança";
        }
        return "Tipo Desconhecido";
    }

    private static void menuConta(Conta conta){
        int op;
        do {
            String tipoConta = (conta instanceof ContaCorrente) ? "Conta Corrente" : "Conta Poupança";
            
            String[] opcoes = {"Consultar Saldo", "Sacar", "Depositar", "Recarregar o celular", 
                            "Transferir", "Pix", "Imprimir Extrato", "Voltar ao Menu Principal"};
            
            op = JOptionPane.showOptionDialog(null, 
                    "===== BANCO TIO PATINHAS - SISTEMA BANCÁRIO =====\n" +
                    "Tipo: " + tipoConta + "\n" +
                    "Titular: " + conta.getTitular().getNome() + "\n" +
                    "Escolha uma opção:", 
                    "Menu da Conta - " + tipoConta, 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.INFORMATION_MESSAGE, 
                    null, opcoes, opcoes[0]);

            // Verificar senha para todas as opções exceto voltar (7)
            if (op != 7 && op != JOptionPane.CLOSED_OPTION) {
                boolean senhaCorreta = false;
                int tentativas = 0;
                final int MAX_TENTATIVAS = 3;

                while (!senhaCorreta && tentativas < MAX_TENTATIVAS) {
                    String senhaDigitada = JOptionPane.showInputDialog(
                        "Digite a senha para confirmar a operação:\n" +
                        "Tentativa " + (tentativas + 1) + " de " + MAX_TENTATIVAS);
                    
                    if (senhaDigitada == null) {
                        op = -1; // Cancela a operação atual
                        break;
                    }

                    if (conta.verificarSenha(senhaDigitada)) {
                        senhaCorreta = true;
                    } else {
                        tentativas++;
                        if (tentativas < MAX_TENTATIVAS) {
                            JOptionPane.showMessageDialog(null, 
                                "Senha incorreta! Você tem mais " + (MAX_TENTATIVAS - tentativas) + " tentativa(s).");
                        } else {
                            JOptionPane.showMessageDialog(null, 
                                "Número máximo de tentativas excedido! Operação cancelada.");
                            op = -1; // Cancela a operação atual
                            break;
                        }
                    }
                }
                
                if (!senhaCorreta && op != -1) {
                    continue; // Volta para o início do loop se a senha não foi confirmada
                }
            }

            switch (op) {
                case 0:
                    // CHAMA O MÉTODO QUE CONSULTA SALDO
                    conta.consultarSaldo();
                    break;

                case 1:
                    String valorSaqueStr = JOptionPane.showInputDialog("Digite o valor para saque: R$ ");
                    if (valorSaqueStr == null) break;
                    try {
                        double valorSaque = Double.parseDouble(valorSaqueStr);
                        conta.sacar(valorSaque);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Valor inválido!");
                    }
                    break;

                case 2:
                    String valorDepStr = JOptionPane.showInputDialog("Digite o valor para depósito: R$ ");
                    if (valorDepStr == null) break;
                    try {
                        double valorDep = Double.parseDouble(valorDepStr);
                        conta.depositar(valorDep);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Valor inválido!");
                    }
                    break;

                case 3:
                    String telefone = JOptionPane.showInputDialog("Número do celular:");
                    if (telefone == null) break;

                    String[] opcoesRecarga = {"Valor personalizado", "Recarga padrão (R$20)"};
                    int tipoRecarga = JOptionPane.showOptionDialog(null, 
                            "Escolha o tipo de recarga:", 
                            "Recarga de Celular", 
                            JOptionPane.DEFAULT_OPTION, 
                            JOptionPane.QUESTION_MESSAGE, 
                            null, opcoesRecarga, opcoesRecarga[0]);

                    if (tipoRecarga == 0) {
                        String valorRecargaStr = JOptionPane.showInputDialog("Valor da recarga: R$");
                        if (valorRecargaStr == null) break;
                        try {
                            double valorRecarga = Double.parseDouble(valorRecargaStr);
                            conta.recarga(telefone, valorRecarga);
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Valor inválido!");
                        }
                    } else if (tipoRecarga == 1) {
                        conta.recarga(telefone);
                    }
                    break;

                case 4:
                    // CHAMA O MÉTODO TRANSFERIR QUE SOLICITA CONTA DESTINO POR ÍNDICE
                    transferir(conta);
                    break;

                case 5:
                    // CHAMA MÉTODO PARA OPERAÇÃO COM PIX
                    menuPix(conta);
                    break;

                case 6:
                    // NOVA OPÇÃO - IMPRIMIR EXTRATO
                    conta.imprimirExtrato();
                    break;

                case 7:
                    JOptionPane.showMessageDialog(null, "Voltando ao menu principal...");
                    return; // Sai do método menuConta, voltando para menuPrincipal

                default:
                    if (op == JOptionPane.CLOSED_OPTION) {
                        // Quando fecha a janela, volta para o menu principal
                        return;
                    }
                    break;
            }
        } while (op != 7 && op != JOptionPane.CLOSED_OPTION);
    }

    // TRANSFERÊNCIAS ADAPTADAS PARA RECEBER O NÚMERO DA CONTA DESTINO (ÍNDICE)
    private static void transferir(Conta contaOrigem) {
        String indiceAgenciaDestinoStr = JOptionPane.showInputDialog(
            "Informações das Agências para Transferência:\n" +
            "Agência 0: Código 2000\n" +
            "Agência 1: Código 2001\n" +
            "Agência 2: Código 2002\n\n" +
            "Digite o índice da agência destino (0, 1 ou 2):");
        
        if (indiceAgenciaDestinoStr == null) return;
        
        int indiceAgenciaDestino;
        try {
            indiceAgenciaDestino = Integer.parseInt(indiceAgenciaDestinoStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Índice inválido!");
            return;
        }

        if (indiceAgenciaDestino < 0 || indiceAgenciaDestino >= 3 || agencias[indiceAgenciaDestino] == null) {
            JOptionPane.showMessageDialog(null, "Agência destino não encontrada!");
            return;
        }

        String indiceContaDestinoStr = JOptionPane.showInputDialog(
            "Informações das Contas Destino:\n" +
            "Conta 0: " + getTipoConta(0) + " - " + clientes[0].getNome() + "\n" +
            "Conta 1: " + getTipoConta(1) + " - " + clientes[1].getNome() + "\n" +
            "Conta 2: " + getTipoConta(2) + " - " + clientes[2].getNome() + "\n\n" +
            "Digite o índice da conta destino (0, 1 ou 2):");
        
        if (indiceContaDestinoStr == null) return;
        
        int indiceContaDestino;
        try {
            indiceContaDestino = Integer.parseInt(indiceContaDestinoStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Índice inválido!");
            return;
        }

        if (indiceContaDestino < 0 || indiceContaDestino >= 3 || contas[indiceContaDestino] == null) {
            JOptionPane.showMessageDialog(null, "Conta destino não encontrada!");
            return;
        }

        Conta contaDestino = contas[indiceContaDestino];

        // VERIFICA SE A CONTA PERTENCE A AGÊNCIA ESCOLHIDA
        if (contaDestino.getAgencia() != agencias[indiceAgenciaDestino]) {
            JOptionPane.showMessageDialog(null, "A conta informada não pertence à agência escolhida!");
            return;
        }

        String valorTransfStr = JOptionPane.showInputDialog("Valor da transferência: R$ ");
        if (valorTransfStr == null) return;
        
        try {
            double valorTransf = Double.parseDouble(valorTransfStr);
            // Executa a transferência
            contaOrigem.transferir(contaDestino, valorTransf);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor inválido!");
        }
    }

    // MENU PIX /MÉTODO
    private static void menuPix(Conta contaAtual) {
        int opcaoPix;
        do {
            String tipoConta = (contaAtual instanceof ContaCorrente) ? "Conta Corrente" : "Conta Poupança";
            
            String[] opcoesPix = {"Realizar PIX", "Voltar ao Menu da Conta"};
            opcaoPix = JOptionPane.showOptionDialog(null, 
                    "Menu PIX - Sistema de Transferência Instantânea\nSelecione a opção:", 
                    "Menu PIX", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.INFORMATION_MESSAGE, 
                    null, opcoesPix, opcoesPix[0]);

            switch (opcaoPix) {
                case 0:
                    String chaveDestino = JOptionPane.showInputDialog("Chave PIX do destinatário:");
                    if (chaveDestino == null) break;
                    
                    Conta contaDestino = sistemaPix.consultarChave(chaveDestino);

                    if (contaDestino == null) {
                        JOptionPane.showMessageDialog(null, "Chave não encontrada!");
                        break;
                    }

                    String valorPixStr = JOptionPane.showInputDialog("Digite o valor do PIX: R$ ");
                    if (valorPixStr == null) break;
                    
                    try {
                        double valorPix = Double.parseDouble(valorPixStr);
                        contaAtual.transferirPix(valorPix, contaDestino, sistemaPix);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Valor inválido!");
                    }
                    break;

                case 1:
                    JOptionPane.showMessageDialog(null, "Voltando ao menu da conta...");
                    return; // Sai do menuPix, voltando para menuConta

                default:
                    if (opcaoPix == JOptionPane.CLOSED_OPTION) {
                        return; // Quando fecha a janela, volta para o menu anterior
                    }
                    break;
            }
        } while (opcaoPix != 1 && opcaoPix != JOptionPane.CLOSED_OPTION);
    }
}