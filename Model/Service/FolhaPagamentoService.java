package ProjetoFixo.Model.Service;

import ProjetoFixo.Model.Funcionario;
import ProjetoFixo.Model.TipoContrato;

import java.util.List;

public class FolhaPagamentoService {
    public void emitirRelatorioCustos(List<Funcionario> listaDeFuncionarios){
        double totalCLT = 0.0;
        double totalPJ = 0.0;
        double totalGeral = 0.0;

        for (Funcionario f: listaDeFuncionarios){
            double salarioLiquido = f.getTipoContrato ().calcularSalarioLiquido (f.getSalario ());
            if (f.getTipoContrato () == TipoContrato.CLT){
                totalCLT += salarioLiquido;
            } else if (f.getTipoContrato () == TipoContrato.PJ) {
            totalPJ += salarioLiquido;
        }

        totalGeral += salarioLiquido;
        }

        System.out.println("\n=================================");
        System.out.println("   RELATÓRIO FINANCEIRO DA FOLHA ");
        System.out.println("=================================");
        System.out.println("Total Líquido CLT : R$ " + totalCLT);
        System.out.println("Total Líquido PJ  : R$ " + totalPJ);
        System.out.println("---------------------------------");
        System.out.println("CUSTO TOTAL MENSAL: R$ " + totalGeral);
        System.out.println("=================================");


    }

}
