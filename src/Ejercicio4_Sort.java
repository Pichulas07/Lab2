public class Ejercicio4_Sort {

    public static void main(String[] args) {
        int[] numbers = {4,1,5,2,3};

        
        sort(numbers);
        LowHighNumber(numbers);
        
    }

    private static void sort(int[] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length-1-i; j++) {
                if (array[j] > array[j +1]) {
                    int tem = array[j];
                    array[j] = array[j+1];
                    array[j+1] = tem;
                }
            }
        }
    }

    private static void LowHighNumber(int[] array){

        int high = 0;
        int low = array[0];

        for (int i = 0; i < array.length; i++) {
            if (array[i]%2 != 0 && array[i] > high ) {
                high = array[i];
            }

            if (array[i]%2 == 0 && array[i] < low) {
                low = array[i];
            }

        }

        System.out.println("El numero impar más alto es: " + high 
            + "\n El numero par más bajo es: " + low);
    }
}