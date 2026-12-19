import java.awt.*;
import java.util.ArrayList;

public class ReceitaFictia {
       // private List<String> contribuintes; // por enquanto é uma lista de String e pode mudar futuramente
        private double taxaImposto;
        public double totalPagar;
        private String metodoPagamento;
        private String doacaoPagamento;
        private double descontoImposto;
        // public int dependentes;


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

        public double GetSalarioM() {
            return salarioMensal;
        }

        // mudar nome desse metodo
        public double SalarioAnual() {
               salarioAnual = salarioMensal * 12;
               return salarioAnual;
        }

        public double GetSalarioAnual() {
            return salarioAnual;
        }

        public void DescontoNorte() {
               // 20% de desconto
               if(salarioAnual > 0 && salarioAnual < 20000.00) {
                   System.out.println("Insento");
               } else if(salarioAnual > 20000.00 && salarioAnual <= 50000.00) {
                   totalPagar = salarioAnual - (salarioAnual * 0.2);
                   var formatar = String.format("%.2f", totalPagar);

                   System.out.println(formatar);
               } else if(salarioAnual > 50000.00 && salarioAnual <= 100000.00) {
                   totalPagar = salarioAnual - (salarioAnual * 0.255);
                   var formatar = String.format("%.2f", totalPagar);

                   System.out.println(formatar);
               } else if(salarioAnual > 100000.00){
                   totalPagar = salarioAnual - (salarioAnual * 0.27);
                   var formatar = String.format("%.2f", totalPagar);

                   System.out.println(formatar);
               } else{
                   System.out.println("Valor inserido invalido tente novamente reniciando o progama");
               }

           }
           public void DescontoSul() {
                if(salarioAnual > 0  && salarioAnual <= 22000.00) {
                    totalPagar = salarioAnual - (salarioAnual * 0.3);
                    var formatar = String.format("%.2f", totalPagar);
                    System.out.println(formatar);

                } else if (salarioAnual > 22000.00 && salarioAnual <= 50000.00) {
                    var totalPagar = salarioAnual - (salarioAnual * 0.10);
                    var formatar = String.format("%.2f", totalPagar);
                    System.out.println(formatar);

                } else if (salarioAnual > 50000.00 && salarioAnual <= 100000.00) {
                    var totalPagar = salarioAnual - (salarioAnual * 0.26);
                    var formatar = String.format("%.2f", totalPagar);
                    System.out.println(formatar);

                } else if(salarioAnual > 100000.00 && salarioAnual <= 144000.00) {
                    totalPagar = salarioAnual - (salarioAnual * 0.50);
                    var formatar = String.format("%.2f", totalPagar);
                    System.out.println(formatar);
                }
           }

           public void DescontoLeste(){
               if(salarioAnual > 0  && salarioAnual <= 22000.00) {
                   totalPagar = salarioAnual - (salarioAnual * 0.4);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);

               } else if (salarioAnual > 22000.00 && salarioAnual <= 50000.00) {
                   var totalPagar = salarioAnual - (salarioAnual * 0.23);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);

               } else if (salarioAnual > 50000.00 && salarioAnual <= 100000.00) {
                   var totalPagar = salarioAnual - (salarioAnual * 0.30);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);

               } else if(salarioAnual > 100000.00 && salarioAnual <= 144000.00) {
                   totalPagar = salarioAnual - (salarioAnual * 0.40);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);
               }
           }
           public void DescontoOeste(){
               if(salarioAnual > 0  && salarioAnual <= 22000.00) {
                   System.out.println("Insento");

               } else if (salarioAnual > 22000.00 && salarioAnual <= 50000.00) {
                   var totalPagar = salarioAnual - (salarioAnual * 0.3);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);

               } else if (salarioAnual > 50000.00 && salarioAnual <= 100000.00) {
                   var totalPagar = salarioAnual - (salarioAnual * 0.30);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);

               } else if(salarioAnual > 100000.00 && salarioAnual <= 144000.00) {
                   totalPagar = salarioAnual - (salarioAnual * 0.50);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);
               }
           }

        }








/*

  public void DescontoSul() {
               // 23.3% de desconto
               if (salarioAnual > 0) {
                   System.out.println("Insento");
               } else if(salarioAnual > 20000.00 && salarioAnual <= 50000.00) {
                 var totalPagar = salarioAnual - (salarioAnual * 2.33);
                 var formatar = String.format("%.2f", totalPagar);
                 System.out.println(formatar);
               } else if(salarioAnual > 50000.00 && salarioAnual <= 100000.00) {
                   var totalPagar = salarioAnual - (salarioAnual * 2.33);
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);
               } else if(salarioAnual > 100000.00){
                   var formatar = String.format("%.2f", totalPagar);
                   System.out.println(formatar);
        }

*/