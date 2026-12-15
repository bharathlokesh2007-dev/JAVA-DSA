import java.util.*;

class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int min = Integer.MAX_VALUE;
        int sec = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            if(arr[i] < min) {
                sec = min;
                min = arr[i];
            }
            else if(arr[i] < sec && arr[i] != min) {
                sec = arr[i];
            }
        }

        if(sec == Integer.MAX_VALUE) {
            System.out.println("Second smallest does not exist");
        }
        else {
            System.out.println("Second smallest: " + sec);
        }
    }
}