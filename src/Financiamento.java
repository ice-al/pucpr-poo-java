public class Financiamento {
    private double valorImovel;
    private double valorFinanciamento;

    public Financiamento(double valorImovel, double valorFinanciamento) {
        if (valorImovel <= 0 || valorFinanciamento <= 0) {
            throw new IllegalArgumentException("Valores devem ser maiores que zero.");
        }
        this.valorImovel = valorImovel;
        this.valorFinanciamento = valorFinanciamento;
    }

    public double getValorImovel() {
        return valorImovel;
    }

    public double getValorFinanciamento() {
        return valorFinanciamento;
    }
}
