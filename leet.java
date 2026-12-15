class main {
    public static void main(String[] args)
    {
        int[] arr = {2,4,6,8,10};
        int len = arr.length;
        int l = 1;
        int r = 3;
        int sum = 0;
        for(int i = l; i <= r;i++)
        {
            sum+=arr[i];
        }
        System.out.println(sum);
    }
}

class main1
{
    public static void main(String[] args)
    {
        int[] arr = {2,4,6,8,10};
        int len = arr.length;
        int[] sum = new int[len];
        sum[0] = arr[0];
        for(int i=1;i < len;i++)
        {
            sum[i] = sum[i-1]+arr[i];
        }
        int l = 1;
        int r = 3;
        int add;
        if(l == 0)
        {
            add = sum[r];   
        }
        else
        {
            add = sum[r]-sum[l-1];
        }
        System.out.println(add);
    }
}

class main2
{
    public static void main(String[] args)
    {
        int[] arr = {2,4,6,8,10};
        int len = arr.length;
        int[] sum = new int[len];
        sum[0] = arr[0];
        for(int i=1;i < len;i++)
        {
            sum[i] = sum[i-1]+arr[i];
        }
        for(int i = 0; i < len;i++)
        {
            System.out.println(sum[i]);
        }
    }
}

class main3
{
    public static void main(String[] args)
    {
        int[] arr = {2,4,6,8,10};
        int len = arr.length;
        int[] sum = new int[len];
        sum[len-1] = arr[len-1];
        for(int i= len-2;i >=0;i--)
        {
            sum[i] = arr[i]+sum[i+1];
        }
        for(int i = len-1;i >= 0;i--)
        {
            System.out.println(sum[i]);
        }
    }
}

class main4
{
    public static void main(String[] args)
    {
        int[] arr = {1,3,5,2,2};
        int len = arr.length;
        int pivot;
        for(int i =1;i < len-2;i++)
        {
            pivot = i;
            int left = 0;
            int right = 0;
            for(int j = 0;j < len;j++)
            {
                if(i < pivot)
                {
                    left = left+arr[j];
                }
                else if(i > pivot)
                {
                    right = right+arr[j];
                }
            }
            if(left == right)
            {
                System.out.println(i);
            }
        }


    }
}

class main5
{
    public static void main(String[] args)
    {
        int[] arr ={1,3,5,2,2};
        int ts = 0;
        for(int i = 0; i < arr.length;i++)
        {
            ts+=arr[i];
        }
        int ls = 0;
        for(int i = 0; i < arr.length;i++)
        {
            int rs = ts-ls-arr[i];
            if(ls == rs)
            {
                System.out.println(i);
                return;
            }
            ls += arr[i];
        }
    }
}

class main6
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4};
        int len = arr.length;
        int[] arr1 = new int[len];
        int pivot;
        for(int i = 0; i < len;i++)
        {
            pivot = 1;
            for(int j = 0;j<len;j++)
            {
                if(i != j)
                {
                    pivot *= arr[j];
                }
                arr1[i] = pivot;
            }
        }
        for(int num: arr1)
        {
            System.out.println(num);
        }
    }
}

class main7
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4};
        int n = arr.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = 1;

        for(int i = 1; i < n; i++)
        {
            prefix[i] = prefix[i-1] * arr[i-1];
        }

        suffix[n-1] = 1;

        for(int i = n-2; i >= 0; i--)
        {
            suffix[i] = suffix[i+1] * arr[i+1];
        }

        int[] result = new int[n];

        for(int i = 0; i < n; i++)
        {
            result[i] = prefix[i] * suffix[i];
        }

        for(int name : result)
        {
            System.out.println(name);
        }
    }
}