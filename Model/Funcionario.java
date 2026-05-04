package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.AcessoSistema;

public abstract class Funcionario extends Pessoa implements AcessoSistema {
    private String senha;
    private double salario;
    private TipoContrato TipoContrato;

    public abstract void imprimirCracha();

    //Construtor Funcionário
    public Funcionario (String nome, String cpf, double salario, TipoContrato TipoContrato) {
       if (salario <0){
           throw new IllegalArgumentException ("O salário não pode ser negativo!");
       }

     super (nome, cpf);
     this.salario = salario;
     this.TipoContrato = TipoContrato;
    }

    public final void baterPonto(){
        System.out.println (this.nome + " registrou o ponto no sistema.");
    }

    public void imprime(){
        super.imprime ();
        System.out.println ("Salario: R$ "+this.salario);
        System.out.println ("ID do contrato:" + this.TipoContrato.getId() + " " + this.TipoContrato.getNomeApresentacao ());
        System.out.println ("Sálario Líquido: R$:" + this.TipoContrato.calcularSalarioLiquido (salario));
    }

    public TipoContrato getTipoContrato () {
        return TipoContrato;
    }

    public void setTipoContrato (TipoContrato tipoContrato) {
        TipoContrato = tipoContrato;
    }
    public double getSalario () {
        return salario;
    }

    public void setSalario (double salario) {
        this.salario = salario;
    }

    public String getSenha () {
        return senha;
    }

    public void setSenha (String senha) {
        this.senha = senha;
    }
    @Override
    public boolean login (String palavraPasse) {
        if (this.senha.equals (palavraPasse)){
            System.out.println ("Acesso Permitido");
            return true;
        }
        System.out.println ("Acesso Negado");
        return false;
    }
}
