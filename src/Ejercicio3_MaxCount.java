public class Ejercicio3_MaxCount{
    public static int maxNum(int[]a){
    int max = 0;
    for (int idx = 0; idx < a.length; idx++) {
        if (a[idx] > max) {
            max = a[idx];
        }
    }
     return max;  
    }

    public static int count(int[]a){
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == maxNum(a)) {
            count++;
        }
        }
     return count;
    
    }
    
}