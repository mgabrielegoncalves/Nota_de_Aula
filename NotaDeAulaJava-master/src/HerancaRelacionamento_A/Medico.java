package HerancaRelacionamento_A;

public class Medico {
    protected String nome;
    protected String crm;
    protected boolean trabalhaNoHospital;

    public Medico(String nome, String crm, boolean trabalhaNoHospital) {
        this.nome = nome;
        this.crm = crm;
        this.trabalhaNoHospital = trabalhaNoHospital;
    }

    public void tratarPaciente() {
        System.out.println(nome + " está tratando um paciente.");
    }
}
