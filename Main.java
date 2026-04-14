package ProjetoFixo;
import ProjetoFixo.Model.*;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main () {

        Gerente gerente = new Gerente("Giovana", "111.222.333-44", 8000.0, "TI", TipoContrato.CLT, "123456");
        Desenvolvedor dev = new Desenvolvedor("Guilherme", "999.888.777-66", 6000.0, TipoContrato.PJ, "Backend", "Java");
        RelatorioPagamento maquinaDeRelatorio = new RelatorioPagamento ();

        List<Funcionario> listaDaEmpresa = new ArrayList<> ();

        listaDaEmpresa.add (gerente);
        listaDaEmpresa.add (dev);

        System.out.println ("Iniciando pagamento geral");
        for (Funcionario funcionario : listaDaEmpresa){
            maquinaDeRelatorio.gerarRelatorio (funcionario);
        }


        AuditorExterno auditor = new AuditorExterno ("Calos","433.444.232-44","coxinha123");
        CatracaRH catraca = new CatracaRH ();

        catraca.permitirEntrada (gerente,"123456");

        catraca.permitirEntrada (auditor,"senha_errada");

        catraca.permitirEntrada (dev,"123456");


    }

}
