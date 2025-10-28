public class Mesa {
    private Integer numeroMesa;
    private Double totalGeral;
    private Integer quantidadePessoas;
    private Double comida;
    private Double refrigerante;
    private Double sobremesa;
    private Double cerveja;

    public Mesa(Integer numeroMesa, Integer quantidadePessoas) {
        this.numeroMesa = numeroMesa;
        this.totalGeral = 0.00;
        this.quantidadePessoas = quantidadePessoas;
        this.comida = 30.00;
        this.refrigerante = 5.00;
        this.sobremesa = 6.00;
        this.cerveja = 10.00;
    }

    public Integer getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(Integer numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public Double getTotalGeral() {
        return totalGeral;
    }

    public void setTotalGeral(Double totalGeral) {
        this.totalGeral = totalGeral;
    }

    public Integer getQuantidadePessoas() {
        return quantidadePessoas;
    }

    public void setQuantidadePessoas(Integer quantidadePessoas) {
        this.quantidadePessoas = quantidadePessoas;
    }

    public Double getComida() {
        return comida;
    }

    public void setComida(Double comida) {
        this.comida = comida;
    }

    public Double getRefrigerante() {
        return refrigerante;
    }

    public void setRefrigerante(Double refrigerante) {
        this.refrigerante = refrigerante;
    }

    public Double getSobremesa() {
        return sobremesa;
    }

    public void setSobremesa(Double sobremesa) {
        this.sobremesa = sobremesa;
    }

    public Double getCerveja() {
        return cerveja;
    }

    public void setCerveja(Double cerveja) {
        this.cerveja = cerveja;
    }

    public void adicionarPessoas(int adicaoPessoas){
        this.quantidadePessoas += adicaoPessoas;
    }
    
    public void adicionarComida(Double quantidadeKG){
        double valor = quantidadeKG * this.comida;
        this.totalGeral += valor;
    }

    public void adicionarSobremesa(Double quantidadeSobremesa){
        double valor = quantidadeSobremesa * this.sobremesa;
        this.totalGeral += valor;
    }

    public void adicionarRefrigerante(Double quantidadeRefrigerante){
        double valor  = quantidadeRefrigerante * this.refrigerante;
        this.totalGeral += valor;
    }

    public void adicionarCerveja(Double quantidadeCerveja){
        double valor = quantidadeCerveja * this.refrigerante;
        this.totalGeral += valor;
    }

    public void fecharConta(){
        System.out.println("Conta fechada! Total geral = " + getTotalGeral());

    }

    public Double totalPessoa(){
        return this.totalGeral / this.quantidadePessoas;

    }


    public void emitirNota(){
        System.out.println("Total geral = " + getTotalGeral());
        System.out.println("Total por pessoa = " + totalPessoa());

    }

    public int mostrarPessoas(int pessoasMesa){
        int pessoas = pessoasMesa;
        return pessoas;

    }

}
