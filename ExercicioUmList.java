public class ExercicioUmList {

    private int[] dados;
    private int tamanho;

    public ExercicioUmList() {
        dados = new int[10];
        tamanho = 0;
    }

    public void add(int valor) {
        dados[tamanho] = valor;
        tamanho++;
    }

    //get...

    //remove...

    //e demais métodos que julgar necessário daqui pra frentee
}