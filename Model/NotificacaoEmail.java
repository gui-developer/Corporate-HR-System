package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.ServicoNotificacao;

public class NotificacaoEmail implements ServicoNotificacao {
    @Override
    public void enviarComprovante (Funcionario funcionario) {
        System.out.println("📧 EMAIL ENVIADO: Comprovante de salário enviado para o email corporativo de " + funcionario.getNome ());
    }
}
