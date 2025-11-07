class Cliente {
    private String nome;
    private int codigo;
    private static int contador = 0; // contador de clientes

    // Construtor sem parâmetro
    public Cliente() {
        contador++;
        this.codigo = contador;
    }

    // Construtor com nome
    public Cliente(String nome) {
        this();
        this.nome = nome;
    }

    // Getters e Setters
    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter do contador
    public static int getContador() {
        return contador;
    }
}