public class BubbleSort {
    public BubbleSort (){}

    public void sortAscendente (int numeros[]) {
        for(int i = 0; i < numeros.length; i++) {
            for(int j = i+1; j < numeros.length; j++) {
                //Comparación
                if (numeros[i] > numeros[j]) {
                    //si sumple -> intercambio
                    int aux = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = aux;
                }
            }
        }
    }
}
