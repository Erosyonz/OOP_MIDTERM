import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static Thread[] array;
    public static int[] FibResults;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = scanner.nextInt();

        array =  new Thread[n];
        FibResults = new int[n];


        for(int i = 0; i<n; i++){
            array[i] = new Thread(new FibRunnable(i));
        }

//        for(int i = 0; i<n-1; i++){
//            array[i].start();
//        }


//        for(Thread t: array){
//            try {
//                t.join();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
        long b = System.currentTimeMillis();
        array[n-1].start();

        try {
            array[n-1].join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        long a = System.currentTimeMillis();
        System.out.println("Thread runtime: " + (a-b));


        for(int i = 0; i<n; i++){
            System.out.print(FibResults[i] + " ");
        }


    }
}