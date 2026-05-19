package ProjetoFixo.Model;

import ProjetoFixo.Model.Exceptions.SalarioInvalidoException;
import ProjetoFixo.Model.Interfaces.AcessoSistema;

public abstract class Funcionario extends Pessoa implements AcessoSistema {
    private String senha;
    private double salario;
    private TipoContrato TipoContrato;

    public abstract void imprimirCracha();

    //Construtor Funcionário
    public Funcionario (String nome, String cpf, double salario, TipoContrato TipoContrato) {
     super (nome, cpf);
     this.setSalario (salario);
     this.TipoContrato = TipoContrato;
    }

    public void setSalario(double novoSalario){
        if (novoSalario < 0){
            throw new SalarioInvalidoException ("Erro no RH: O salário não pode ser zero e nem negativo!");
        }
        this.salario = novoSalario;
    }


    public final void baterPonto(){
        System.out.println (this.getNome () + " registrou o ponto no sistema.");
    }

    public abstract double calcularBonus();


    public void imprime(){
        super.imprime ();
        System.out.println ("Salário: R$ "+this.salario);
        System.out.println ("ID do contrato:" + this.TipoContrato.getId() + " " + this.TipoContrato.getNomeApresentacao ());
        System.out.println ("Salário Líquido: R$:" + this.TipoContrato.calcularSalarioLiquido (salario));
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
