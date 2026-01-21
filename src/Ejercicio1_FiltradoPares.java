public class Ejercicio1_FiltradoPares {
    
     private static int countSize(int[]a, int[]b){
            int parA = 0;
        int parB = 0;
        for (int i = 0; i < a.length-1; i++) {
           if (a[i]%2 == 0) {
            parA++;
           }
        }
        for (int i = 0; i < b.length-1; i++) {
           if (b[i]%2 == 0) {
            parB++;
           }
        }
            int total = parA + parB;
        return total;
        }
    
    public static int[] parNumber(int[]a, int[]b){
        int contA = 0;
        int contB = 0;
        int[]other = new int[countSize(a, b)];
        
        
         for (int i = 0; i < a.length-1; i++) {
        if (a[i]%2 == 0) {
            
             other[contA] = a[i];
             contA++;
             
        }
    }
        for (int i = 0; i < b.length-1; i++) {
            
            if (b[i]%2 == 0) {
            other[contA + contB] = b[i];
            contB++;
        }
        
    }
    
    return other;
   }

   public static void main(String[] args) {
       int[]a = {1,2,3,4,5,6,7,8};
       int[]b = {10,11,12,13,14,15};

       int[]c = parNumber(a, b);
       for (int index = 0; index < c.length; index++) {
            System.out.println(c[index]);
       }
   }
}
