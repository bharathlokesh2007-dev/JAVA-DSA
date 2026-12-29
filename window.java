class main
{
    public static void main(String[] args)
    {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int sum = 0;

        for(int i = 0; i < k; i++)
        {
            sum += arr[i];
        }
        System.out.println(sum);
        int max =sum;
        for(int i = k; i < arr.length; i++)
        {
            sum = sum - arr[i-k] + arr[i];
            if(max < sum)
            {
                max = sum;
            }
            System.out.println(sum);
        }
        System.out.println("Max = "+max);
    }
}


class main1
{
    public static void main(String[] args)
    {
        int [] arr = {1,3,2,6,-1,4,1,8,2};
        int k = 5;
        double avg =0;
        for(int i =0;i<k;i++)
        {
            avg+=arr[i];
        }
        System.out.println(avg/k);
        for(int i=k;i<arr.length;i++)
        {
            avg = avg-arr[i-k]+arr[i];
            System.out.println(avg/k);
        }
    }
}

