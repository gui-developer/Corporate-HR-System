package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.AcessoSistema;
import ProjetoFixo.Model.Interfaces.AssinaturaEletronica;

public class AuditorExterno extends Pessoa implements AcessoSistema, AssinaturaEletronica {
    private String senha;

    public AuditorExterno (String nome, String cpf, String senha) {
        super (nome, cpf);
        this.senha = senha;
    }

    @Override
    public boolean login (String palavraPasse) {
        if (this.senha.equals (palavraPasse)){
            System.out.println ("Auditor Externo: Acesso Permitido");
            return true;
        }
        System.out.println ("Acesso Negado");
        return false;
    }

    @Override
    public void assinarDocumento (String nomeDocumento) {
        System.out.println ("O Auditor Externo " + this.getNome () + " assinou o documento " + nomeDocumento);
    }
}
