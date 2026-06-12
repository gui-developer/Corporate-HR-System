package ProjetoFixo.Model;

import ProjetoFixo.Model.Exceptions.ExportacaoFalhouException;

import java.io.FileWriter;
import java.io.IOException;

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


    public void exportarParaBanco(Funcionario funcionario) throws ExportacaoFalhouException{
        System.out.println ("A abrir conexão com o Banco de Dados...");
        boolean bancoCaiu = true;

        if (bancoCaiu){
            throw new ExportacaoFalhouException ("Falha da Rede: Não foi possível conectar ao banco de dados");
        }
        System.out.println("Relatório do " + funcionario.getNome () + " exportado com sucesso!");
    }

    public void gerarHoleriteEmArquivo(Funcionario funcionario){
        System.out.println ("A gerar holerite físico para o funcionário " + funcionario.getNome () + "...");

        try(FileWriter escritorDeArquivo = new FileWriter ("holerite_" + funcionario.getNome () + ".txt")){
            escritorDeArquivo.write("===================================\n");
            escritorDeArquivo.write("       RECIBO DE PAGAMENTO         \n");
            escritorDeArquivo.write("===================================\n");
            escritorDeArquivo.write("Funcionario: " + funcionario.getNome () + "\n");
            escritorDeArquivo.write("Documento (CPF): " + funcionario.getCpf () + "\n");

            double salarioLiquido = funcionario.getTipoContrato ().calcularSalarioLiquido (funcionario.getSalario ());
            escritorDeArquivo.write("Valor Depositado: R$ " + salarioLiquido + "\n");
            escritorDeArquivo.write("===================================\n");

            System.out.println("Arquivo TXT gerado com sucesso!");

        } catch (IOException e) { // O FileWriter obriga o try/catch (Checked Exception)
            System.out.println("Erro do Sistema: Falha ao gravar o arquivo no disco.");
        }
    }








}
