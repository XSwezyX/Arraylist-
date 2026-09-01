public class Main {
public static void main(String[] args) throws Exception {
Vetor lista = new Vetor(10);

    lista.add(0, new Competidor("Henrique", 13));
    lista.add(1, new Competidor("Jerilson", 15));
    lista.add(2, new Competidor("cabecinha", 16));
    lista.add(3, new Competidor("João", 20));
    lista.add(4, new Competidor("Carlos", 18));
    lista.add(5, new Competidor("Jessica", 20));
    lista.add(6, new Competidor("Ana", 20));

    System.out.println("Inseridos.");

    lista.bubbleSort();

    System.out.println("\nRanking:");
    lista.mostraLista();

    int empatados = lista.contarEmpatesNotopo();

    System.out.println("\nEmpatados no topo: " + empatados);

    if (empatados > 1) {
        System.out.println("\nDesempate:");

        int vencedor = lista.desempatarTopo(empatados);

        System.out.println("Vencedor: " + lista.get(vencedor).getNome());
    } else {
        System.out.println("Vencedor: " + lista.get(0).getNome());
    }
}


}