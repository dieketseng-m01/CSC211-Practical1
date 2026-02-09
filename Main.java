import java.util.Random;
import java.util.HashMap;
public class Main {
    static Random rand= new Random();
    public static void main(String[] args){
        System.out.println("slowshuffle: ");
        printArray(slowshuffle(10));
        System.out.println("biasedshuffle:" );
        printArray(biasedshuffle(10));
        System.out.println("shuffle:" );
        printArray(shuffle(10));
    }
    static void printArray(int[] A){
        for (int x : A){

        }
    }


}
