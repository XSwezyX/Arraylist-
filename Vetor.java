import java.util.Random;

public class Vetor {
Competidor[] A;
int capacity;
int size;

public Vetor(int capacity) {
    A = new Competidor[capacity];
    this.size = 0;
    this.capacity = capacity;
}

public boolean isEmpy() {
    if (size == 0)
        return true;
    else
        return false;
}

public int size() {
    return size;
}

public Competidor get(int i) throws Exception {
    if (i >= size)
        throw new Exception("Posição inexistente");
    return A[i];
}

public void set(int i, Competidor n) throws Exception {
    if (i >= size)
        throw new Exception("Posição inexistente");
    A[i] = n;
}

public void add(int i, Competidor n) throws Exception {
    if (size == A.length)
        throw new Exception("Lista cheia");

    if (i > size)
        throw new Exception("Posição invalida para inserir");

    for (int x = size; x > i; x--) {
        A[x] = A[x - 1];
    }

    A[i] = n;
    size++;
}

public void remove(int i) throws Exception {
    if (i > size)
        throw new Exception("Posição inexistente");

    if (isEmpy())
        throw new Exception("Lista Vazia");

    for (int x = i; x < size - 1; x++) {
        A[x] = A[x + 1];
    }

    size--;
}

public int search(Competidor n) {
    for (int i = 0; i < size; i++) {
        if (A[i].equals(n))
            return i;
    }

    return -1;
}

public int contarEmpatesNotopo() {
    if (size == 0)
        return 0;

    int empates = 0;
    int qtdeMaior = A[0].getQtdeBolas();

    for (int i = 0; i < size; i++) {
        if (A[i].getQtdeBolas() == qtdeMaior) {
            empates++;
        }
    }

    return empates;
}

public int desempatarTopo(int qtdeBolas) {
    Random random = new Random();

    int[] sorteios = new int[qtdeBolas];

    for (int i = 0; i < qtdeBolas; i++) {
        sorteios[i] = random.nextInt(100) + 1;
        System.out.println(A[i].getNome() + ": " + sorteios[i]);
    }

    int maior = sorteios[0];
    int vencedor = 0;

    for (int i = 1; i < qtdeBolas; i++) {
        if (sorteios[i] > maior) {
            maior = sorteios[i];
            vencedor = i;
        }
    }

    return vencedor;
}

public void bubbleSort() {
    Competidor temp;

    for (int i = 0; i < size; i++) {
        for (int j = 1; j < size - i; j++) {
            if (A[j - 1].getQtdeBolas() < A[j].getQtdeBolas()) {
                temp = A[j - 1];
                A[j - 1] = A[j];
                A[j] = temp;
            }
        }
    }
}

public void mostraLista() {
    for (int i = 0; i < size; i++) {
        System.out.println(
            (i + 1) + " - " +
            A[i].getNome() + " - " +
            A[i].getQtdeBolas()
        );
    }
}


}