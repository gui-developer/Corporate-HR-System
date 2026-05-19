package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.AcessoSistema;
import ProjetoFixo.Model.Interfaces.AssinaturaEletronica;

public class Gerente extends Funcionario implements AcessoSistema, AssinaturaEletronica {
    private String departamento;
    private String senha;

    //Construtor Gerente
    public Gerente (String nome, String cpf, double salario, String departamento, TipoContrato TipoContrato, String senha) {
        super (nome, cpf, salario, TipoContrato);
        this.departamento = departamento;
        this.setTipoContrato(TipoContrato);
        this.senha = senha;
    }


    @Override
    public void imprimirCracha () {
        System.out.println ("===========");
        System.out.println ("CRACHÁ DE ACESSO");
        System.out.println ("Nome:"+ this.getNome ());
        System.out.println ("CARGO: GERENTE DE "+ this.departamento);
        System.out.println ("Bonus teste: " + this.calcularBonus ());
        System.out.println ("===========");
    }

    @Override
    public double calcularBonus () {
        return this.getSalario ()*0.10;
    }

    @Override
    public void imprime(){
        super.imprime ();
        System.out.println ("Departamento: " + this.departamento);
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

    @Override
    public void assinarDocumento (String nomeDocumento) {
        System.out.println ("O Gerente " + this.getNome () + " assinou o documento " + nomeDocumento);
    }

    public void pagarBonusPLR(){
        System.out.println("💰 BÔNUS VIP: O Gerente " + this.getNome ()+ " recebeu R$ 2000.00 de PLR!");
    }

}
