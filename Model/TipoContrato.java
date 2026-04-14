package ProjetoFixo.Model;

public enum TipoContrato {
    CLT(1, "Contrato de Trabalho (CLT)") {
        @Override
        public double calcularSalarioLiquido (double salarioBase) {
            return salarioBase * 0.90;
        }
    },
    PJ(2, "Pessoa Jurídica (PJ)") {
        @Override
        public double calcularSalarioLiquido (double salarioBase) {
            return salarioBase;
        }
    },
    ESTAGIO(3,"Contrato de Estagio") {
        @Override
        public double calcularSalarioLiquido (double salarioBase) {
            return salarioBase + 100;
        }
    },
    JOVEM_APRENDIZ(4, "Jovem Aprendiz") {
        @Override
        public double calcularSalarioLiquido(double salarioBase){
            return salarioBase + 200;
        }
    }


    ;

    private final int id;
    private final String nomeApresentacao;



    TipoContrato(int id, String nomeApresentacao){
        this.id = id;
        this.nomeApresentacao = nomeApresentacao;
    }

    // Método do tipo enum
    public static TipoContrato buscaPorId (int idProcurado){

        //Percorre todas as opções que existem no enum (CLT, PJ, ESTAGIO, JOVEM APRENDIZ)
        for (TipoContrato contratoAtual : TipoContrato.values()){

            // O values() é um superpoder do Enum: devolve um array com todas as opções (CLT, PJ, ESTAGIO)
            if (contratoAtual.getId () == idProcurado){
                return contratoAtual;
            }
        }
        return null;
    }

    @Override
    public String toString () {
        return "TipoContrato{" +
                "id=" + id +
                ", nomeApresentacao='" + nomeApresentacao + '\'' +
                '}';
    }

    public int getId () {
        return id;
    }

    public String getNomeApresentacao () {
        return nomeApresentacao;
    }

    public abstract double calcularSalarioLiquido(double salarioBase);
}
