package ProjetoFixo.Model;

public class RelatorioPagamento {
    // O que está dentro dos parênteses é o Parãmetro Polimórfico!
    public void gerarRelatorio(Funcionario funcionario){
        System.out.println ("Gerando Relatorio de Pagamento");
        funcionario.imprime ();

        double salarioLiquido = funcionario.TipoContrato.calcularSalarioLiquido (funcionario.salario);
        System.out.println ("Valor a transferir : R$ "+ salarioLiquido);
        System.out.println ("-----------------------------------------");
    }
}
