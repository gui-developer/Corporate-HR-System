package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.AcessoSistema;

public class CatracaRH {
    public void permitirEntrada(AcessoSistema usuario,String senhaDigitada){
        System.out.println ("INICIANDO CATRACA ELETRÔNICA");

        boolean acessoLiberdado = usuario.login (senhaDigitada);

        if (acessoLiberdado) {
            System.out.println ("Catraca liberada! Pode entrar.");
        }else{
            System.out.println ("Catraca Bloqueada! Segurança acionada.");
        }
        System.out.println ();
    }
}
