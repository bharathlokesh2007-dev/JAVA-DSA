import java.util.*;
class main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int sec = Integer.MIN_VALUE;
        for(int i = 0;i < arr.length;i++)
        {
            if(arr[i] > max)
            {
                sec = max;
                max = arr[i];

            }
        }
        System.out.println(sec);

    }
}