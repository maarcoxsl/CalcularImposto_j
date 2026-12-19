public class Contribuinte extends  ReceitaFictia {
    private String nomeC;
    private int idadeC;
    private String cpf;
    private String regiaoC;
    private double salarioM; // M = mensal
    private double salarioA; // A = anual


    public Contribuinte(String nomeC, String cpf, String regiao, double salarioM, double salarioA) {
        this.nomeC = nomeC;
        this.cpf = cpf;
        this.regiaoC = regiao;
        this.salarioM = salarioM;
        this.salarioA = salarioA;
    }
    public String NomeValido(){
        if(nomeC ==null || nomeC.isEmpty()){
            throw  new IllegalArgumentException("O nome do fictio deve ser informado");
        }
        return nomeC;
    }
    public int ValidarIdade(){
        if(idadeC < 18 || idadeC > 99) {
            throw new IllegalArgumentException("Idade Invalida. Tente novamente");
        }
        return idadeC;
    }

    public String Regiao(){
        if(regiaoC==null || regiaoC.isEmpty()){
            throw new IllegalArgumentException("é nescessário digitar uma região valida !!");
        }
        return regiaoC;
    }

    public String cpf(){
         if(cpf==null || cpf.isEmpty()){
             throw  new RuntimeException("CPF Invalido. Tente novamente");
         }
        return cpf;
    }




}
