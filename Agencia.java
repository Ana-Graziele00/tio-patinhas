class Agencia {
    private int codigo;
    private static int contador = 0; // contador de agências

    // Construtor sem parâmetro
    public Agencia() {
        contador++;
        this.codigo = contador;
    }

    // Construtor com código
    public Agencia(int codigo) {
        this.codigo = codigo;
    }

    // Getter
    public int getCodigo() {
        return codigo;
    }

    // Getter do contador
    public static int getContador() {
        return contador;
    }
}
