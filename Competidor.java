public class Competidor {
    private String nome;
    private int qtdeBolas;

    Competidor(String nome, int qtdeBolas){
        this.nome=nome;
        this.qtdeBolas = qtdeBolas;
    }
   
    public void setNome(String nome){
        this.nome = nome;

    }

public int getQtdeBolas(){
    return qtdeBolas;
}
public String getNome(){
    return nome;
}
}
