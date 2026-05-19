package ProjetoFixo.Model;

public abstract class Pessoa {
    private String nome;
    private String cpf;

    public Pessoa (String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;

        if (  nome == null || nome.isBlank()){
            throw new IllegalArgumentException ("O nome não pode ser vazio!");
        }
    }

    public String getCpf () {
        return cpf;
    }

    public void setCpf (String cpf) {
        this.cpf = cpf;
    }

    public String getNome () {
        return nome;
    }

    public void setNome (String nome) {
        this.nome = nome;
    }

    public void imprime(){
        System.out.println ("------ Dados ------");
        System.out.println ("Nome: "+ this.nome);
        System.out.println ("CPF: " + this.cpf);
    }

}
