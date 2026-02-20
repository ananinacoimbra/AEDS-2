import java.text.NumberFormat;
import java.LocalDate;

public class ProdutoPerecivel{
    private double desconto = 0.25;
    private LocalDate dataDeValidade;
    private int prazoDesconto = 7;


    public void ProdutoPerecivel extend Produto (String descricao, double precoCusto, double margemLucro, LocalDate validade){
        descricao = desc;
        this.precoCusto = precoCusto;
        this.margemLucro = lucro;
        this.validade = validade;
    }
     
    public double valorVenda(){
        double novoValor = precoCusto*desconto;
    }
    
    @Override
    public String toString(){
          NumberFormat novoValor = NumberFormat.getCurrencyInstance();
        return String.format("NOME: %s: %s", descricao, novoValor.format(valorDeVenda()));
    }
}