import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Financiamento> lista = new ArrayList<>();

        lista.add(new Financiamento(200000, 220000));
        lista.add(new Financiamento(300000, 380000));
        lista.add(new Financiamento(150000, 155000));
        lista.add(new Financiamento(250000, 275000));

        double totalImoveis = 0;
        double totalFinanciamentos = 0;

        for (Financiamento f : lista) {
            totalImoveis += f.getValorImovel();
            totalFinanciamentos += f.getValorFinanciamento();
        }

        System.out.println("Total de todos os imóveis: R$ " + totalImoveis);
        System.out.println("Total de todos os financiamentos: R$ " + totalFinanciamentos);
    }
}
