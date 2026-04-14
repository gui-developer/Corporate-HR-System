package ProjetoFixo.Model;

public abstract class Pessoa {
    protected String nome;
    protected String cpf;

    public Pessoa (String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public void imprime(){
        System.out.println ("------ Dados ------");
        System.out.println ("Nome: "+ this.nome);
        System.out.println ("CPF: " + this.cpf);
    }

}
