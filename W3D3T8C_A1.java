class main
{
    public static void main(String[] args) {
        int[] arr = {-5, 2, 3, -1, 4, -8, 6};
        int st = 0;
        int ed = 0;
        int cs;
        int max = Integer.MIN_VALUE;
        for(int i = 0;i < arr.length;i++)
        {
            cs = 0;
            for(int j = i;j < arr.length;j++)
            {
                cs+= arr[j];
                if(cs > max)
                {
                    max = cs;
                    st = i;
                    ed = j;
                }
            }
        }
        System.out.println("Profit: "+max);
        System.out.println("Starting Index: "+st);
        System.out.println("Ending Index: "+ed);
        for(int k = st; k <= ed;k++)
        {
            System.out.print(arr[k]+",");
        }
    }
}

class main1
{
    public static void main(String[] args)
    {
        int[] arr ={-5, 2, 3, -1, 4, -8, 6};
        int st = 0;
        int ed = 0;
        int cs = arr[0];
        int max = Integer.MIN_VALUE;
        int ts = arr[0];
        for(int i=0; i < arr.length;i++)
        {
            if(arr[i] > arr[i]+cs)
            {
                ts = i;
                cs = arr[i];
            }
            else
            {
                cs+= arr[i];
            }
            if(cs > max)
            {
                max = cs;
                st = ts;
                ed = i;
            }
        }
        System.out.println("PROFIT: "+max);
        System.out.println("Start: "+st);
        System.out.println("End: "+ed);
    }
}