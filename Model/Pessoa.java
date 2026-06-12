package ProjetoFixo.Model;

import ProjetoFixo.Model.Exceptions.CpfInvalidoException;

public abstract class Pessoa {
    private String nome;
    private String cpf;

    public Pessoa (String nome, String cpf) {
        this.nome = nome;
        this.setCpf (cpf);

        if (  nome == null || nome.isBlank()){
            throw new IllegalArgumentException ("O nome não pode ser vazio!");
        }
    }


    public String getCpf () {
        return cpf;
    }

    public void setCpf (String novoCpf) {
        String cpfLimpo = novoCpf.replace (".","").replace ("-","");
        if (cpfLimpo.length ()!=11){
            throw new CpfInvalidoException ("CPF invalido!");
        }
        this.cpf = novoCpf;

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
