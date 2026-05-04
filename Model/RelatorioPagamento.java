package ProjetoFixo.Model;

public class RelatorioPagamento {
    // O que está dentro dos parênteses é o Parametro Polimórfico!
    public void gerarRelatorio(Funcionario funcionario){
        System.out.println ("----- GERANDO RELATÓRIO DE PAGAMENTO -----");
        funcionario.imprime ();

        double salarioLiquido = funcionario.getTipoContrato ().calcularSalarioLiquido (funcionario.getSalario ());
        System.out.println ("Valor a transferir : R$ "+ salarioLiquido);

        if(funcionario instanceof Gerente g){
            g.pagarBonusPLR ();
        }

        System.out.println ("----------------------------------------");
    }
}
