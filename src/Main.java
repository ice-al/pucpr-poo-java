import java.io.*;
import java.text.NumberFormat;
import java.util.*;

//CLASSES SERIALIZÁVEIS

// Classe vira serializável
class Financiamento implements Serializable {
    // Controle de versão da classe
    protected String tipo;
    protected double valorImovel;
    protected int prazoFinanciamento;
    protected double taxaJurosAnual;

    public Financiamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual) {
        this.valorImovel = valorImovel;
        this.prazoFinanciamento = prazoFinanciamento;
        this.taxaJurosAnual = taxaJurosAnual;
    }

    public double calcularParcela() {
        double taxaMensal = (taxaJurosAnual / 100) / 12;
        int prazoMeses = prazoFinanciamento * 12;
        return valorImovel * (taxaMensal * Math.pow(1 + taxaMensal, prazoMeses)) /
                (Math.pow(1 + taxaMensal, prazoMeses) - 1);
    }

    public double calcularTotalFinanciamento() {
        return calcularParcela() * (prazoFinanciamento * 12);
    }

    public String printarTipo() {
        return tipo != null ? tipo : "Genérico";
    }

    @Override
    public String toString() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return "Tipo: Financiamento " + printarTipo() +
                "\nValor do imóvel: " + nf.format(valorImovel) +
                "\nPrazo: " + prazoFinanciamento + " anos" +
                "\nTaxa de juros: " + taxaJurosAnual + "%" +
                "\nParcela mensal: " + nf.format(calcularParcela()) +
                "\nValor total do financiamento: " + nf.format(calcularTotalFinanciamento());
    }
    public String toFileString() {
        return String.format(Locale.US, "GEN;%f;%d;%f", valorImovel, prazoFinanciamento, taxaJurosAnual);
    }
}

// Subclasse marcada como serializável
class FinanciamentoApartamento extends Financiamento {
    private int andar;

    public FinanciamentoApartamento(double valorImovel, int prazo, double taxa, int andar) {
        super(valorImovel, prazo, taxa);
        this.tipo = "Apartamento";
        this.andar = andar;
    }


    @Override
    public String toString() {
        return super.toString() + "\nAndar do apartamento: " + andar;
    }
    @Override
    public String toFileString() {
        return String.format(Locale.US, "APT;%f;%d;%f;%d", valorImovel, prazoFinanciamento, taxaJurosAnual, andar);
    }

}

// Subclasse serializável
class FinanciamentoCasa extends Financiamento {

    private double areaConstruida;

    public FinanciamentoCasa(double valorImovel, int prazo, double taxa, double areaConstruida) {
        super(valorImovel, prazo, taxa);
        this.tipo = "Casa";
        this.areaConstruida = areaConstruida;
    }

    @Override
    public String toString() {
        return super.toString() + "\nÁrea construída: " + areaConstruida + " m²";

    }
    @Override
    public String toFileString() {
        return String.format(Locale.US, "CASA;%f;%d;%f;%f", valorImovel, prazoFinanciamento, taxaJurosAnual, areaConstruida);
    }

}

// CLASSE PRINCIPAL
public class Main {
    public static void main(String[] args) {
        String caminhoArquivo = "financiamentos.dat";
        ArrayList<Financiamento> listaFinanciamentos = new ArrayList<>();

        // Adiciona objetos ao ArrayList
        listaFinanciamentos.add(new FinanciamentoApartamento(300000, 20, 7.2, 5));
        listaFinanciamentos.add(new FinanciamentoCasa(450000, 25, 8.0, 150));
        listaFinanciamentos.add(new FinanciamentoApartamento(250000, 15, 6.8, 10));
        listaFinanciamentos.add(new FinanciamentoCasa(380000, 30, 7.5, 180));

       try (PrintWriter writer = new PrintWriter("financiamentos.txt")) {
            for (Financiamento f : listaFinanciamentos) {
                writer.println(f.toFileString());
            }
        } catch (
                IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }

// Lê dados do arquivo e recria ArrayList
        ArrayList<Financiamento> financiamentosLidos = new ArrayList<>();
        try (
                Scanner scanner = new Scanner(new File("financiamentos.txt"))) {
            while (scanner.hasNextLine()) {
                String[] partes = scanner.nextLine().split(";");
                String tipo = partes[0];
                double valor = Double.parseDouble(partes[1]);
                int prazo = Integer.parseInt(partes[2]);
                double taxa = Double.parseDouble(partes[3]);

                switch (tipo) {
                    case "APT":
                        int andar = Integer.parseInt(partes[4]);
                        financiamentosLidos.add(new FinanciamentoApartamento(valor, prazo, taxa, andar));
                        break;
                    case "CASA":
                        double area = Double.parseDouble(partes[4]);
                        financiamentosLidos.add(new FinanciamentoCasa(valor, prazo, taxa, area));
                        break;
                    default:
                        financiamentosLidos.add(new Financiamento(valor, prazo, taxa));
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }

        // Exibe dados
        System.out.println("\n=== FINANCIAMENTOS LIDOS DO ARQUIVO ===");
        for (Financiamento f : financiamentosLidos) {
            System.out.println("\n" + f);
        }

        System.out.println("=====SERIALIZACAO=====");
        // SERIALIZAÇÃO: Salva os objetos no arquivo.dat
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caminhoArquivo))) {
            oos.writeObject(listaFinanciamentos);  // Escreve o ArrayList no arquivo

        } catch (IOException e) {
            System.err.println("Erro ao salvar os dados: " + e.getMessage());
        }

        // DESSERIALIZAÇÃO: Lê de volta o arquivo
        ArrayList<Financiamento> listaLida = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(caminhoArquivo))) {
            listaLida = (ArrayList<Financiamento>) ois.readObject();  // Lê o ArrayList do arquivo
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler os dados: " + e.getMessage());
        }

        // Exibe os itens lidos
        if (listaLida != null) {
            int i = 1;
            for (Financiamento f : listaLida) {
                System.out.println("Financiamento #" + i++);
                System.out.println(f);
                System.out.println("-----------------------------");
            }
        }
    }
}
