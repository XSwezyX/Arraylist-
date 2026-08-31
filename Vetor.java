public class Vetor {
    String []A;
    int capacity;
    int size;

    public static void main(String[] args){
    
    }

    public Vetor(int capacity){
        A = new String[capacity];
        this.size = 0;
        this.capacity = capacity;
    }

    public boolean isEmpy(){
        if (size == 0) 
            return true;
        else
            return false;
    } 

    public int size(){
        return size;
    }

    public String get(int i) throws Exception {
        if(i >= size)
            throw new Exception("Posição inexistente");
        return A[i];
    }

    public void set (int i, String n) throws Exception { 
        if(i >= size)
            throw new Exception("Posição inexistente");
        A[i] = n;
    }

    public void add(int i, String n) throws Exception {
        if(size==A.length)
            throw new Exception("Lista cheia");
        if(i>size)
            throw new Exception("Posição invalida para inserir");
        

        for (int x = size; x>i; x--){
            A[x]=A[x-1];
        }
        A[i] = n;
        size++;

    }
    public void remove(int i) throws Exception{
        if(i>size)
            throw new Exception("Posição inexistente");
        if(isEmpy())
            throw new Exception("Lista Vazia");
        for(int x= i;x<size-2;x++){
            A[i]=A[x+1];
        }
        size--;
    }
    public int search(String n){
        for (int i=0;i<size;i++){
            if(A[i].equals(n))
                return i;
        }
        return -1;
    }
    public void mostraLista(){
        System.out.println("Conteudo da lista");
        for (int i=0;i<size;i++){
            System.out.println(A[i]);
        }
    }
    }

