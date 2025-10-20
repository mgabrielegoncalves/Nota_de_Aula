package HerancaRelacionamento_A;

public class Cirurgiao extends Medico {
    public Cirurgiao(String nome, String crm, boolean trabalhaNoHospital) {
        super(nome, crm, trabalhaNoHospital);
    }

    @Override
    public void tratarPaciente() {
        System.out.println(nome + " está tratando um paciente em cirurgia.");
    }

    public void fazerIncisao() {
        System.out.println(nome + " está fazendo uma incisão cirúrgica.");
    }
}
