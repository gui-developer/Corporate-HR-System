package ProjetoFixo;
import ProjetoFixo.Model.*;
import ProjetoFixo.Model.Interfaces.ServicoNotificacao;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main () {

        Gerente gerente = new Gerente("Giovana", "111.222.333-44", 8000.0, "TI", TipoContrato.CLT, "123456");
        //Desenvolvedor dev = new Desenvolvedor("Guilherme", "999.888.777-66", 6000.0, TipoContrato.PJ, "Backend", "Java");
        RelatorioPagamento maquinaDeRelatorio = new RelatorioPagamento ();

        //Diretor diretor = new Diretor ("Elliot", "111.222.333-44", 10000.0,TipoContrato.CLT,"912345");


        List<Funcionario> listaDaEmpresa = new ArrayList<> ();
        listaDaEmpresa.add (gerente);

        //listaDaEmpresa.add (dev);
        //listaDaEmpresa.add (diretor);


        System.out.println ("Iniciando pagamento geral");
        for (Funcionario funcionario : listaDaEmpresa){
            maquinaDeRelatorio.gerarRelatorio (funcionario);
        }


        AuditorExterno auditor = new AuditorExterno ("Calos","433.444.232-44","coxinha123");
        CatracaRH catraca = new CatracaRH ();


        ServicoNotificacao mensageiro = new NotificacaoEmail ();

        mensageiro.enviarComprovante (gerente);


        System.out.println ("\n---- TESTANDO A SEGURANÇA DO SISTEMA ----");

        try{
            System.out.println ("RH: Tentando cadastrar um funcionário sem senha");
            Gerente funcionarioTeste = new Gerente("Hacker", "000", -999.0, "Ti", TipoContrato.CLT, null);
            System.out.println ("RH: Funcionário cadastrado com sucesso!");
        }catch (IllegalArgumentException e ){
            System.out.println ("Sistema bloqueado! Erro");
            System.out.println (e.getMessage ());
        }

        System.out.println ("O sistema não crashou");

    }

}
