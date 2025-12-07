package favoritesequence;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.time.StopWatch;

public class FavoriteSequenceTest {

    public static void main(String[] args) {
        FavoriteSequence f = new FavoriteSequence();
        StopWatch tiempo = new StopWatch();

        int[] secuencia = {9, 2, 7, 1, 5, 3, 2, 3, 4, 5, 6, 7, 87, 8, 97, 4, 2, 1, 34, 5, 677, 8, 9, 9, 7, 55, 3, 2, 323, 323, 234, 45, 7678, 8766, 34, 3434, 32, 21, 33, 3, 5, 6, 7, 8, 9, 12, 12, 45};
        System.out.println("\nINSTANCIA 1");
        System.out.println("TAMAÑO SECUENCIA: " + secuencia.length);
        System.out.println("SECUENCIA: {9, 2, 7, 1, 5,3,2,3,4,5,6,7,87,8,97,4,2,1,34,5,677,8,9,9,7,55,3,2, 323, 323, 234,45, 7678, 8766, 34, 3434,32,21, 33,3,5,6, 7,8 ,9, 12, 12, 45}");

        tiempo.start();
        int[] resultadoBruto = f.metodoCandido(secuencia.length, secuencia.clone());
        tiempo.stop();
        System.out.print("RESULTADO METODO CANDIDO: ");
        for (int num : resultadoBruto) {
            System.out.print(num + " ");
        }
        System.out.println();
        long micros = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso: " + micros + " microsegundos\n");
        tiempo.reset();

        tiempo.start();
        int[] resultadoOptimo = f.metodoOptimo(secuencia.length, secuencia.clone());
        tiempo.stop();
        System.out.print("RESULTADO METODO OPTIMO: ");
        for (int num : resultadoOptimo) {
            System.out.print(num + " ");
        }
        System.out.println();
        micros = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso: " + micros + " microsegundos\n");
        tiempo.reset();

        int[] secuencia2 = {3, 4, 5, 2, 9, 1, 1};
        System.out.println("\nINSTANCIA 2");
        System.out.println("TAMAÑO SECUENCIA: " + secuencia2.length);
        System.out.println("SECUENCIA: {3, 4, 5, 2, 9, 1, 1}");

        tiempo.start();
        int[] resultadoBruto2 = f.metodoCandido(secuencia2.length, secuencia2.clone());
        tiempo.stop();
        System.out.print("RESULTADO METODO CANDIDO: ");
        for (int num : resultadoBruto2) {
            System.out.print(num + " ");
        }
        System.out.println();
        micros = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso: " + micros + " microsegundos\n");
        tiempo.reset();

        tiempo.start();
        int[] resultadoOptimo2 = f.metodoOptimo(secuencia2.length, secuencia2.clone());
        tiempo.stop();

        System.out.print("RESULTADO METODO OPTIMO: ");
        for (int num : resultadoOptimo2) {
            System.out.print(num + " ");
        }
        System.out.println();
        micros = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso: " + micros + " microsegundos\n");
        tiempo.reset();

        int[] secuencia3 = {8, 4, 3, 1, 2, 7, 8, 7, 9, 4, 2};
        System.out.println("\nINSTANCIA 3");
        System.out.println("TAMAÑO SECUENCIA: " + secuencia3.length);
        System.out.println("SECUENCIA: {8, 4, 3, 1, 2, 7, 8, 7, 9, 4, 2}");
        tiempo.start();
        int[] resultadoBruto3 = f.metodoCandido(secuencia3.length, secuencia3.clone());
        tiempo.stop();
        System.out.print("RESULTADO METODO CANDIDO: ");
        for (int num : resultadoBruto3) {
            System.out.print(num + " ");
        }
        System.out.println();
        micros = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso: " + micros + " microsegundos\n");
        tiempo.reset();

        tiempo.start();
        int[] resultadoOptimo3 = f.metodoOptimo(secuencia3.length, secuencia3.clone());
        tiempo.stop();
        System.out.print("RESULTADO METODO OPTIMO: ");
        for (int num : resultadoOptimo3) {
            System.out.print(num + " ");
        }
        System.out.println();
        micros = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso: " + micros + " microsegundos\n");
        tiempo.reset();

    }
}
