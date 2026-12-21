import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ReceitaFictia {
       private List<Contribuinte> contribuintes = new ArrayList<>(); // por enquanto é uma lista de String e pode mudar futuramente
        private double taxaImposto;
        public double totalPagar;
        private String metodoPagamento;
        private String doacaoPagamento;
        private double descontoImposto;

        public double ValidaTaxaImposto(){
            if(taxaImposto<0){
                throw  new IllegalArgumentException("Taxa de Imposto Invalido");
            }
            return taxaImposto;
        }

       public void totalPagar(){
            if(totalPagar< 0){
                throw  new IllegalArgumentException("Total Pagar Invalido. Valor não pode ser menor do que zero");
            }
       }
       public void metodoPagamento(){
            if(metodoPagamento.isEmpty()){
                throw  new IllegalArgumentException("Metodo de Pagamento Invalido.Não pode ser vazio. Digite alguma coisa");
           }
       }

       public void doacaoPagamento(){
            if(doacaoPagamento.isEmpty()){
                throw  new IllegalArgumentException("Não pode ser vazio. Digite alguma coisa");
            }
       }
       public void descontoImposto(){
            if(descontoImposto<0){
                throw new IllegalArgumentException("Valor nao pode ser menor ou igual a zero");
            }
       }
}







