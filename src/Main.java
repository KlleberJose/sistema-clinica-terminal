import model.Agenda;
import model.Medico;
import model.Paciente;

public class Main {
    public static void main(String[] args) {

        Medico olival = new Medico("Olival", "Oftalmologista");
        Medico ericLacerda = new Medico("Eric Lacerda", "Urologista");

        Paciente julio = new Paciente("Julio Cesar", "111.222.333-00", 25, "8588889999");
        Paciente marcelia = new Paciente("Marcelia Gondim", "444.555.666-00", 32, "8511112222");
        Paciente pedro = new Paciente("Pedro Junior", "777.888.888-00", 17, "8533334444");
        Paciente camila = new Paciente("Camila Silva", "123.456.789-00", 45, "8555556666");

        Agenda agenda1 = new Agenda(olival);
        agenda1.setData("25/12/2025");
        agenda1.adicionar(pedro);
        agenda1.adicionar(marcelia);
        agenda1.apresentarListaDePacientes();

        System.out.println("-------------------------");

        Agenda agenda2 = new Agenda(ericLacerda);
        agenda2.setData("31/12/2025");
        agenda2.adicionar(julio);
        agenda2.adicionar(camila);
        agenda2.apresentarListaDePacientes();
    }
}
