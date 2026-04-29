package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.AcessoSistema;

public abstract class Funcionario extends Pessoa implements AcessoSistema {
    protected String senha;
    protected double salario;
    protected TipoContrato TipoContrato;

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
