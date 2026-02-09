import java.util.Random;
import java.util.HashMap;
public class Main {
    static Random rand = new Random();

    public static void main(String[] args) {
        System.out.println("slowshuffle: ");
        printArray(slowshuffle(10));
        System.out.println("biasedshuffle:");
        printArray(biasedshuffle(10));
        System.out.println("shuffle:");
        printArray(shuffle(10));
    }

    static void printArray(int[] A) {
        for (int x : A) {
            System.out.println(x + " ");
        }
        System.out.println();
    }

    static int[] slowshuffle(int N) {
        int[] shuffled = new int[N];
        boolean[] isNotPresent = new boolean[N + 1];
        for (int i = 1; i <= N; i++) {
            isNotPresent[i] = true;
        }
        int i = 0;
        while (i < N - 1) {
            int r = rand.nextInt(N) + 1;
            if (isNotPresent[r]) {
                shuffled[i] = r;
                isNotPresent[r]=false;
                i++;
            }
        }
        for( int r=1;r<=N;r++){
            if(isNotPresent[r]){
                shuffled[N-1]=r;
                break;
            }
        }
        return shuffled;
    }
    static int[] biasedshuffle(int N){
        int[] shuffle=new int[N];
        for(int i =0; i<N;i++){
            int r = rand.nextInt();
            int temp= shuffle[i];
            shuffle[i]=shuffle[r];
            shuffle[r]=temp;
        }
        return shuffle;
    }

}



