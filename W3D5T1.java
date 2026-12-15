import java.util.*;
class main
{
    public static void main(String[] args) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] arr = {10,20,10,50,40};
        int[] copy = Arrays.copyOf(arr,arr.length);
        Arrays.sort(copy);
        int rank = 1;
        for(int i = 0; i < copy.length;i++)
        {
            if(!map.containsKey(copy[i]))
            {
                map.put(copy[i],rank);
                rank++;
            }
        }
        for(int i = 0; i < arr.length;i++)
        {
            arr[i] = map.get(copy[i]);
        }
        System.out.println(Arrays.toString(arr));
    }
}

class main1
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        Arrays.sort(arr);
        int rank =1;
        for(int i = 0; i < arr.length;i++)
        {
            if(arr[i]==rank)
            {
                rank++;
            }
        }
        System.out.println(rank);
    }
}

class main2 
{
    public static void main(String[] args)
    {
        int[] arr = {10, 20, 30, 40};
        int temp;
        for(int i = 0; i < arr.length-1;i+=2)
        {
            temp = 0;
            if(arr[i+1] > arr[i])
            {
                temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
        for(int i =0; i < arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}


class main3
{
    public static void main(String[] args)
    {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int max;
        for(int i = 0; i <= arr.length-k;i++)
        {
            max = arr[i];
            for(int j = i; j < i+k;j++)
            {
                if(arr[j] > max)
                {
                    max = arr[j];
                }
            }
            System.out.print(max+" ");

        }
    }
}

class main4
{
    public static void main(String[] args)
    {
        
    }
}