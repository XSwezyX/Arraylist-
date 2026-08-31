public class Main {
    public static void main(String[] args) throws Exception {
        Vetor lista = new Vetor(5);

        lista.add(0, "Henrique");
        lista.add(1, "Jerilson");
        lista.set(1, "cabecinha");

        lista.mostraLista();

        lista.add(0, "BIA");
        lista.mostraLista();

        lista.remove(1);
        lista.mostraLista();

    }
}
