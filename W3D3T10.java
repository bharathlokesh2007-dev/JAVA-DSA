import java.util.*;
class main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int[] copy = Arrays.copyOf(arr,n);
        System.out.println(Arrays.toString(copy));

        }
    }