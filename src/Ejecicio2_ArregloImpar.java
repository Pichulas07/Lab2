public class Ejecicio2_ArregloImpar {

    public static void main(String[] args) {

        int[] imparArray = {1,2,3,4,5,6,7};
         
        int middle = imparArray.length/2 ;
        
        

        System.out.println("El numero central es: " + middle 
        + "\nLa suma de los numero de la izquierda es: " + sum(imparArray, middle) 
        + "\nLa multiplicacionde los numeros de las derecha es:  " + multiply(imparArray, middle));
    }


    private static int sum(int[] array, int middle){
        int sum = 0;

        for (int i = 0; i <= middle; i++) {
            sum += array[i];
        }

        return sum;
    }

    private static int multiply(int[] array, int middle){
        int multiply = array[middle];
        for (int i = middle + 1; i < array.length; i++) {
            multiply = multiply*array[i];
        }

        return multiply;
    }
}