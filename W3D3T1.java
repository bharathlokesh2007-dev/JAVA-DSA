import java.util.*;
class main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        //O(n) //O(n)
        for(int i =0; i< arr.length;i++)
        {
            arr[i] = sc.nextInt();
            System.out.println(Arrays.toString(arr));   
        }
    }
}