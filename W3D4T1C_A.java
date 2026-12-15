import java.util.*;
class main
{
    public static void main(String[] args)
    {
        int[] arr ={1,3,5,2,2};
        int n = arr.length;
        int pivot;
        for(int i = 1; i < n-2;i++)
        {
            int ls = 0;
            int rs = 0;
            pivot = i;
            for(int j = 0; j < n;j++)
            {
                if(j < pivot)
                {
                    ls+= arr[j];
                }
                else if(j > pivot)
                {
                    rs += arr[j];
                }
                
            }
            if(ls == rs)
            {
                System.out.println(i);
            }
        }
    }
}

class mainO
{
    public static void main(String[] args)
    {
        int[] arr = {1,3,5,2,2};
        int n = arr.length;
        int ts = 0;
        for(int i = 0; i < n;i++)
        {
            ts+=arr[i];
        }
        int ls = 0;
        for(int i =0; i < n;i++)
        {
            int rs = ts-ls-arr[i];
            if(ls == rs)
            {
                System.out.println(i);
                return;
            }
            ls+=arr[i];
        }
    }
}

class main1
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int[] res = new int[arr.length];
        int pivot;
        for(int i =0; i < arr.length;i++)
        {
            pivot = 1;
            for(int j = 0; j < arr.length;j++)
            {
                if(i != j)
                {
                    pivot *= arr[j];
                }
                res[i] = pivot;
            }
        }
        for(int i = 0; i < arr.length;i++)
        {
            System.out.println(res[i]);
        }
    }
}

class main2
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int n = arr.length;
        for(int i =0; i < n;i++)
        {   
            int ls = 0;
            int rs = 0;
            for(int j = 0; j < n;j++)
            {
                if(i > j)
                {
                    ls+=arr[j];
                    
                }
                else if(i < j)
                {
                    rs+=arr[j];
                    
                }

            }
            System.out.println("left: "+ls);
            System.out.println("Right: "+rs);
        }
    }
}


class main3
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for(int i = 1; i < arr.length;i++)
        {
            prefix[i] = prefix[i-1] + arr[i];
        }
        for(int num:prefix)
        {
            System.out.println(num);
        }
    }
}

class main4
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int[] suffix = new int[arr.length];
        suffix[arr.length-1] = arr[arr.length-1];
        for(int i = arr.length-2; i >=1 ;i--)
        {
            suffix[i] = arr[i]+suffix[i+1];
        }
        for(int i = arr.length-1;i>=1;i--)
        {
            System.out.println(suffix[i]);
        }
    }
}

class main5
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int n = arr.length;

        int ls;
        int rs;
        for(int i = 0; i < n;i++)
        {
            ls = 0;
            rs = 0;
            for(int j = 0; j < n; j++)
            {
                if(i < j)
                {
                    ls+= arr[j];
                }
                else if(i > j)
                {
                    rs+= arr[j];
                }

            }
            System.out.println("Difference: "+Math.abs((ls-rs)));
        }
    }
}

class main6{
    public static void main(String[] args) {
        int[] arr = {1,70,3,4,5,5};
        int tl = 0;
        for(int i = 0; i < arr.length;i++)
        {
            tl += arr[i];
        }
        int ls = 0;
        int rs = 0;
        for(int i = 0; i < arr.length;i++)
        {
            ls += arr[i];
            rs = tl - ls;
            if(ls == rs)
            {
                System.out.println("Found");
                break;
            }
            else
            {
                System.out.println("Not Found");
                break;
            }
        }
    }
}

class main7
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int k = 5;
        int sum;
        int count = 0;
        for(int i = 0; i < arr.length; i++)
        {
            sum = 0;
            for(int j =i; j < arr.length;j++)
            {
                sum+=arr[j];
                if(sum == k)
                {
                    count++;
                }
            }
        }
        System.out.println("Count: "+count);
    }
}
class main8
{
    public static void main(String[] args)
    {
        HashSet<Integer> num = new HashSet<>();
        int[] arr = {-1,1,2,3,-3};
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
            if(sum.contains(0))
        }
    }
}