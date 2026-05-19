package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.AcessoSistema;
import ProjetoFixo.Model.Interfaces.AssinaturaEletronica;

public class Diretor extends Funcionario implements AcessoSistema {

    public Diretor (String nome, String cpf, double salario, TipoContrato TipoContrato, String senha) {
        super (nome, cpf, salario, TipoContrato);;
        this.setSenha (senha);

    }

    @Override
    public void imprimirCracha () {
        System.out.println ("Crachá do Diretor: " + this.getNome ());
        System.out.println ("Nível de acesso: Maximo");
    }

    @Override
    public double calcularBonus () {
        return 0;
    }


    @Override
    public boolean login (String palavraPasse) {
        if (this.getSenha ().equals (palavraPasse)){
            System.out.println ("Acesso Permitido");
            return true;
        }
        System.out.println ("Acesso Negado");
        return false;
    }

    @Override
    public void fazerLogout () {
        System.out.println ("Saindo do sistema... Logou realizado com sucesso. Até logo!");
    }
}
