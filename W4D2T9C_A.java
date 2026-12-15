class Kadane1
{
    public static void main(String[] args)
    {
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};

        int sum = 0;
        int max = arr[0];

        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];

            if(sum > max)
            {
                max = sum;
            }

            if(sum < 0)
            {
                sum = 0;
            }
        }

        System.out.println(max);
    }
}

class Kadane2
{
    public static void main(String[] args)
    {
        int[] arr = {2,-3,4,-1,-2,1,5,-3};

        int sum = 0;
        int min = arr[0];

        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];

            if(sum < min)
            {
                min = sum;
            }

            if(sum > 0)
            {
                sum = 0;
            }
        }

        System.out.println(min);
    }
}

class Kadane3
{
    public static void main(String[] args)
    {
        int[] arr = {-8,-3,-6,-2,-5,-4};

        int max = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }

        System.out.println(max);
    }
}


class Kadane4
{
    public static void main(String[] args)
    {
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};

        int sum = 0;
        int max = arr[0];
        int start = 0;
        int end = 0;
        int temp = 0;

        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];

            if(sum > max)
            {
                max = sum;
                start = temp;
                end = i;
            }

            if(sum < 0)
            {
                sum = 0;
                temp = i + 1;
            }
        }

        System.out.println("Maximum sum: " + max);
        System.out.print("Subarray: ");

        for(int i = start; i <= end; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}


class Kadane5
{
    public static void main(String[] args)
    {
        int[] arr = {5,-3,5};

        int total = 0;
        int maxSum = arr[0];
        int minSum = arr[0];
        int max = 0;
        int min = 0;

        for(int i = 0; i < arr.length; i++)
        {
            total += arr[i];

            max = Math.max(arr[i], max + arr[i]);
            maxSum = Math.max(maxSum, max);

            min = Math.min(arr[i], min + arr[i]);
            minSum = Math.min(minSum, min);
        }

        if(maxSum < 0)
        {
            System.out.println(maxSum);
        }
        else
        {
            System.out.println(Math.max(maxSum, total - minSum));
        }
    }
}

class Kadane6
{
    public static void main(String[] args)
    {
        int[] arr = {2,3,-2,4};

        int max = arr[0];
        int min = arr[0];
        int result = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                int temp = max;
                max = min;
                min = temp;
            }

            max = Math.max(arr[i], max * arr[i]);
            min = Math.min(arr[i], min * arr[i]);

            result = Math.max(result, max);
        }

        System.out.println(result);
    }
}


class Kadane7
{
    public static void main(String[] args)
    {
        int[] arr = {1,-2,0,3};

        int keep = arr[0];
        int delete = 0;
        int max = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            delete = Math.max(keep, delete + arr[i]);

            keep = Math.max(arr[i], keep + arr[i]);

            max = Math.max(max, Math.max(keep, delete));
        }

        System.out.println(max);
    }
}


class Kadane8
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,1,2,6,7,5,1};

        int k = 2;
        int l = 3;

        int max = Integer.MIN_VALUE;

        for(int i = 0; i <= arr.length-k; i++)
        {
            int sum1 = 0;

            for(int j = i; j < i+k; j++)
            {
                sum1 += arr[j];
            }

            for(int x = 0; x <= arr.length-l; x++)
            {
                if(x+l <= i || x >= i+k)
                {
                    int sum2 = 0;

                    for(int y = x; y < x+l; y++)
                    {
                        sum2 += arr[y];
                    }

                    max = Math.max(max, sum1 + sum2);
                }
            }
        }

        System.out.println(max);
    }
}

