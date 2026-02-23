public class ListaEstatica {

    private int[] info;
    private int tamanho;

    public ListaEstatica() {
        this.info = new int[10];
        this.tamanho = 0;
    }

    private void redimensionar(){
        int[] novo = new int[info.length + 10];

        for(int i = 0; i < tamanho; i++){
            novo[i] = info[i];
        }
        info = novo;
    }

    public void inserir(int valor){
        if(tamanho == info.length){
            redimensionar();
        }
        info[tamanho] = valor;
        tamanho++;
    }
    
    public void exibir(){
        for(int i = 0; i < tamanho; i++ ){
            System.out.println("Valor: " + i + ": " + info[i]);
        }
    }
    
    public int buscar(int valor){
        for(int i = 0; i < tamanho; i++){
            if(valor == info[i]){
                return i;
            }
        }
        return -1;
    }

    public void retirar(int valor){
        int pos = buscar(valor);

        if(pos == -1){
            return;
        }

        for(int i = pos; i < tamanho -1; i++){
            info[i] = info[i + 1];
        }

        tamanho--;
    }

    public void liberar() {
        info = new int[10];
        tamanho = 0;
    }

    public int obterElemento(int posicao){
        
         if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida!");
        }

        return info[posicao];

    }

    public boolean estaVazia(){
        if(tamanho == 0){
            return true;
        }
        return false;
    }

     public int getTamanho() {
        return tamanho;
    }

     @Override
    public String toString() {

        if (tamanho == 0) {
            return "";
        }

        String resultado = "";

        for (int i = 0; i < tamanho; i++) {
            resultado += info[i];

            if (i < tamanho - 1) {
                resultado += ", ";
            }
        }

        return resultado;
    }
}