package HerancaRelacionamento_A;

public class Main {
    public static void main(String[] args) {
        ClinicoGeral clinico = new ClinicoGeral("Dr. João", "12345", true, true);
        Cirurgiao cirurgiao = new Cirurgiao("Dra. Maria", "67890", true);

        clinico.tratarPaciente();
        clinico.receitar();

        cirurgiao.tratarPaciente();
        cirurgiao.fazerIncisao();
    }
}
