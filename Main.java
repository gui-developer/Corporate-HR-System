package ProjetoFixo;
import ProjetoFixo.Model.*;
import ProjetoFixo.Model.Exceptions.SalarioInvalidoException;
import ProjetoFixo.Model.Interfaces.ServicoNotificacao;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main () {

        Gerente gerente = new Gerente ("Elliot", "111.222.333-44", 10000,"TI",  TipoContrato.CLT ,"123456");
        Desenvolvedor desenvolvedor = new Desenvolvedor ("Lucas","123.321.123.23",5000,TipoContrato.CLT,"Sustentação","Delphi");

        RelatorioPagamento maquinaDeRelatorio = new RelatorioPagamento ();

        List<Funcionario> listaDaEmpresa = new ArrayList<> ();
        listaDaEmpresa.add (gerente);



//        System.out.println ("Iniciando pagamento geral");
//        for (Funcionario funcionario : listaDaEmpresa){
//            maquinaDeRelatorio.gerarRelatorio (funcionario);
//        }

        //AuditorExterno auditor = new AuditorExterno ("Calos","433.444.232-44","coxinha123");
        //CatracaRH catraca = new CatracaRH ();
        //ServicoNotificacao mensageiro = new NotificacaoEmail ();

        //mensageiro.enviarComprovante (gerente);
        try{
            System.out.println ("RH: A tentar alterar o salário da Giovanna para um valor negativo... ");
            gerente.setSalario (-5000.0);
            System.out.println("Se vir esta mensagem, o sistema falhou e aceitou o salário negativo!");
        }catch (SalarioInvalidoException e){
            System.out.println("SISTEMA DE SEGURANÇA ACIONADO!");
            System.out.println("Motivo: " + e.getMessage());
        }
        System.out.println("O programa não foi abaixo (crash) e continua a funcionar normalmente!");

        System.out.println (gerente.getSalario ());
    }
}
