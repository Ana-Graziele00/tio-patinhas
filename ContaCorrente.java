class ContaCorrente extends Conta {
    public ContaCorrente(Cliente titular, double saldoInicial, Agencia agencia) {
        super(titular, saldoInicial, agencia);
    }
    @Override
    public void tipo() {
        System.out.println("Tipo de conta: Corrente");
    }
}