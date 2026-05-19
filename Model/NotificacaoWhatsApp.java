package ProjetoFixo.Model;

import ProjetoFixo.Model.Interfaces.ServicoNotificacao;

public class NotificacaoWhatsApp implements ServicoNotificacao {

    @Override
    public void enviarComprovante (Funcionario funcionario) {
        System.out.println("📱 WHATSAPP ENVIADO: Ping! " + funcionario.getNome ()+ ", o seu salário caiu na conta!");
    }
}
