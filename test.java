class main
{
    public static void main(String[] args) {
        int s = 1234;
        int rev = 0;
        while( s > 0)
        {
            int rem = s % 10;
            rev = rev * 10 + rem;
            s = s/10;

        }
        System.out.println(rev);
    }
}

class main1
{
    public static void main(String[] args)
    {
        int a = 101;
        int num = a;
        int rev = 0;
        while (a > 0)
        {
            int rem = a % 10;
            rev = rev * 10 + rem;
            a = a / 10;
        }
        if(num == rev)
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("NOt a Palindrome");
        }
    }
}

class main2
{
    public static void main(String[] args)
    {
        int start = 10;
        int end = 30;

        for(int num = start; num <= end; num++)
        {
            int count = 0;

            for(int i = 1; i <= num; i++)
            {
                if(num % i == 0)
                {
                    count++;
                }
            }

            if(count == 2)
            {
                System.out.print(num + " ");
            }
        }
    }
}

class main3
{
    public static void main(String[] args)
    {
        int n = 153;
        int a = n;
        int rev = 0;
        while(n > 0)
        {
            int rem =  n % 10;
            rev = rev + rem * rem * rem;
            n = n/10;
        }
        if(a == rev)
        {
            System.out.println("Armstrong number");
        }
        else
        {
            System.out.println("Not an armstrong");
        }
    }
}

class main4
{
    public static void main(String[] args)
    {
        int[] arr = {10,20,5,8,30};
        int l = arr[0];
        for(int i = 0; i < arr.length;i++)
        {
            if(arr[i] > l)
            {
                l = arr[i];
            }
        }
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < l && arr[i] > arr[i+1])
            {
                System.out.println("Second largest: "+arr[i]);
            }
        }
    }
}

class main5
{
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 2, 3, 4, 4, 5};
        int n = arr.length;

        for(int i = 0; i < n; i++)
        {
            int count = 0;

            for(int j = 0; j < i; j++)
            {
                if(arr[i] == arr[j])
                {
                    count++;
                    break;
                }
            }

            if(count == 0)
            {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

class main6
{
    public static void main(String[] args)
    {
        String str = "banana";

        for(int i = 0; i < str.length(); i++)
        {
            int count = 0;
            boolean found = false;

            for(int k = 0; k < i; k++)
            {
                if(str.charAt(i) == str.charAt(k))
                {
                    found = true;
                    break;
                }
            }

            if(!found)
            {
                for(int j = 0; j < str.length(); j++)
                {
                    if(str.charAt(i) == str.charAt(j))
                    {
                        count++;
                    }
                }

                System.out.println(str.charAt(i) + " = " + count);
            }
        }
    }
}