package ProjetoFixo.Model;

public class Desenvolvedor extends Funcionario {
    private String stack;
    private String linguagemPrincipal;

    public Desenvolvedor (String nome, String cpf, double salario, TipoContrato TipoContrato, String stack, String linguagemPrincipal) {
        super (nome, cpf, salario, TipoContrato);
        this.stack = stack;
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public void imprime(){
        super.imprime ();
        System.out.println ("Stack: " + this.stack);
         System.out.println ("Linguagem Principal: " + this.linguagemPrincipal);
    }

    @Override
    public void imprimirCracha () {
        System.out.println ("===========");
        System.out.println ("CRACHÁ DE ACESSO");
        System.out.println ("Nome:"+ this.getNome ());
        System.out.println ("CARGO:"+this.stack);
        System.out.println ("Linguagem Principal: "+this.linguagemPrincipal);
        System.out.println ("===========");
  }

    @Override
    public double calcularBonus () {
        return this.getSalario ()*0.10;
    }
}
