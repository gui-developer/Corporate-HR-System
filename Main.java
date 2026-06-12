package ProjetoFixo;
import ProjetoFixo.Model.*;
import ProjetoFixo.Model.Exceptions.CpfInvalidoException;
import ProjetoFixo.Model.Exceptions.ExportacaoFalhouException;
import ProjetoFixo.Model.Exceptions.SalarioInvalidoException;
import ProjetoFixo.Model.Interfaces.ServicoNotificacao;
import ProjetoFixo.Model.Service.FolhaPagamentoService;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main () {

        Gerente gerente = new Gerente ("Elliot", "111.222.333-41", 10000,"TI",  TipoContrato.CLT ,"123456");
        Desenvolvedor desenvolvedor = new Desenvolvedor ("Lucas","123.321.123.21",5000,TipoContrato.CLT,"Sustentação","Delphi");
        Desenvolvedor desenvolvedor2 = new Desenvolvedor ("Luana","123.321.123.21",4000,TipoContrato.PJ,"Sustentação","Python");

        RelatorioPagamento maquinaDeRelatorio = new RelatorioPagamento ();
        FolhaPagamentoService financeiro = new FolhaPagamentoService ();

        List<Funcionario> listaDaEmpresa = new ArrayList<> ();
        listaDaEmpresa.add (gerente);
        listaDaEmpresa.add (desenvolvedor);
        listaDaEmpresa.add (desenvolvedor2);


        maquinaDeRelatorio.gerarHoleriteEmArquivo (gerente);
        financeiro.emitirRelatorioCustos (listaDaEmpresa);


//        System.out.println ("Iniciando pagamento geral");
//        for (Funcionario funcionario : listaDaEmpresa){
//            maquinaDeRelatorio.gerarRelatorio (funcionario);
//        }

        //AuditorExterno auditor = new AuditorExterno ("Calos","433.444.232-44","coxinha123");
        //CatracaRH catraca = new CatracaRH ();
        //ServicoNotificacao mensageiro = new NotificacaoEmail ();

        //mensageiro.enviarComprovante (gerente);



    }
}
