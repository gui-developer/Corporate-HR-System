package ProjetoFixo.Model.Interfaces;

public interface AcessoSistema {
    //Uma interface é como um contrato. Quem assinar, tem de cumprir as regras!
    boolean login(String palavraPasse);

    // O novo método DEFAULT (Opcional, já vem pronto!)
    default void fazerLogout(){
        System.out.println ("Saindo do sistema... Logou realizado com sucesso. Até logo!");
    }
}
