//classe base do projeto - abstração de veículos - detalhe para o "implements" - uso de interface lembram?
package colege.algoritmos_programacao.aula9;

import java.io.Serializable;
//serializable diz que esse objeto poderá ser enviado para um arquivo
public class Veiculo implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String placa;
    private final String marca;
    private final String modelo;
    private final int ano;

       //no construtor ei já não deixo cadastrar um veículo com dados inválidos
    public Veiculo(String placa, String marca, String modelo, int ano) {
        if (placa == null || placa.isBlank() || marca == null || marca.isBlank()
                || modelo == null || modelo.isBlank() || ano <= 0) {
            throw new IllegalArgumentException("Dados do veículo inválidos.");
        }
        this.placa = placa.trim().toUpperCase(java.util.Locale.ROOT);
        this.marca = marca.trim();
        this.modelo = modelo.trim();
        this.ano = ano;
    }
    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    
    //exibição dos dados
    @Override public String toString() {
        return placa + " | " + marca + " | " + modelo + " | " + ano;
    }
}
