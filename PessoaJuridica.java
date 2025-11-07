public class PessoaJuridica extends Cliente {
    private String cnpj;
     public PessoaJuridica(String nome, String cnpj) {
        super(nome); // chama o construtor da classe Cliente
        this.cnpj = cnpj;
    }

    public String getCnpj() {
         return cnpj; }
    public void setCnpj(String cnpj) {
         this.cnpj = cnpj; }
}