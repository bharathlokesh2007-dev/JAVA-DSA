class main
{
    public static void main(String[] args) {
        int []arr={1,2,3,};
        int sum;
        for(int i = 0; i <= arr.length-1;i++)
        {
            sum = 0;
            for(int j = i; j <= arr.length-1; j++)
            {
                sum += arr[j];
                System.out.println(sum);
            }
        }
    }
}


class main1 {
    public static void main(String[] args) {
        int[] arr = {-8, -3, -6, -2, -5, -4};

        int sum = 0;
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];

            if (sum > max) {
                max = sum;
            }

            if (sum < 0) {
                sum = 0;
            }
        }
        System.out.println(max);
    }
}



class main2 {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int sum = 0;
        int max = arr[0];
        int start = 0;
        int end = 0;
        int temp = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum > max) {
                max = sum;
                start = temp;
                end = i;
            }

            if (sum < 0) {
                sum = 0;
                temp = i + 1;
            }
        }

        System.out.println("Maximum Sum: " + max);
        System.out.println("Start Index: " + start);
        System.out.println("End Index: " + end);

        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

class main3 {
    public static void main(String[] args) {
        int[] arr = {5, -3, 5};

        int total = 0;
        int max = arr[0];
        int min = arr[0];
        int sum1 = 0;
        int sum2 = 0;

        for (int i = 0; i < arr.length; i++) {
            sum1 = Math.max(arr[i], sum1 + arr[i]);
            max = Math.max(max, sum1);

            sum2 = Math.min(arr[i], sum2 + arr[i]);
            min = Math.min(min, sum2);

            total += arr[i];
        }

        int circular = total - min;

        if (max < 0) {
            System.out.println(max);
        } else {
            System.out.println(Math.max(max, circular));
        }
    }
}

class main4 {
    public static void main(String[] args) {
        int[] arr = {5, -3, 5};

        int max = Integer.MIN_VALUE;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int product = 1;

            for (int j = 0; j < n; j++) {
                product *= arr[(i + j) % n];
                max = Math.max(max, product);
            }
        }

        System.out.println("Maximum Circular Product: " + max);
    }
}

class sub {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int lekka = 0;
        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {
            
            for (int j = i; j < arr.length; j++) {
                System.out.print("start: " +i+" "+"end =" +j+" Sub Array: ");            
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
                lekka++;
            }
        }
        System.out.println(lekka);
    }
}

class sub1
{
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int sum;
        int max = arr[0];
        for(int i = 0; i < arr.length;i++)
        {
            sum = 0;
            for(int j = i; j < arr.length; j++)
            {
                sum += arr[j];
                if(sum > max)
                {
                    max = sum;
                }
            }
        }
        System.out.println(max);
    }
}

class sub2
{
    public static void main(String[] args)
    {
        int[] arr = {2,-4,-7,4,3,6};
        int sum;
        int min = arr[0];
        for(int i = 0; i < arr.length; i++)
        {
            sum = 0;
            for(int j = i; j < arr.length; j++)
            {
                sum += arr[j];
                if(min < arr[j])
                {
                    min = sum;
                }
            }
        }
        System.out.println(min);
    }
}

class sub3
{
    public static void main(String[] args)
    {
        int[] arr = {-7,1,4,-2,4,7,-4};
        int sum;
        int positive = 0;
        int negative = 0;
        int neg;
        for(int i = 0; i < arr.length;i++)
        {
            sum = 0;
            neg = 0;
            for(int j= i; j < arr.length; j++)
            {
                sum += arr[j];
                if(sum > 0)
                {
                    positive++;
                }
                neg += arr[j];
                if(neg < 0)
                {
                    negative++;
                }
            }
        }
        System.out.println(positive);
        System.out.println(negative);
    }
}

class sub4
{
    public static void main(String[] args) {
        int[] arr = {10,-40,5,-1,3,4};
        int sum;
        int max = arr[0];
        int k = 3;
        for(int i = 0; i < arr.length; i++)
        {
            sum =0;
            for(int j = i; j < k; j++)
            {
                sum += arr[j];
                if(sum > max)
                {
                    max = sum;
                }
            }
        }
        System.out.println(max);
    }
}

class sub5
{
    public static void main(String[] args)
    {
        int[] arr = {10,-40,5,-1,3,4};
        int sum;
        int k = 3;
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length-k; i++)
        {
            sum = 0;
            for (int j = i; j < i+k; j++)
            {
                sum += arr[j];
            }
            if(sum < min)
            {
                {
                    min = sum;
                }
            }
        }
        System.out.println(min);
    }
}

class sub6
{
    public static void main(String[] args)
    {
        int[] arr = {10,-40,5,-1,3,4};
        int count;
        int max = arr[0];
        int start = 0;
        int end = 0;
        for(int i = 0; i < arr.length; i++)
        {
            count = 0;
            for(int j = i; j < arr.length;j++)
            {
                count += arr[j];
                if(count > max)
                {
                    max = count;
                    start = i;
                    end = j;
                }
            }
        }
        System.out.println(max);
        System.out.println(start);
        System.out.println(end);
    }
}

class sub7
{
    public static void main(String[] args)
    {
        int[] arr = {-7,1,4,-2,4,7,-4};

        int max = 0;

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = i; j < arr.length; j++)
            {
                if(arr[j] <= 0)
                {
                    break;
                }

                int length = j-i+1;

                if(length > max)
                {
                    max = length;
                }
            }
        }

        System.out.println(max);
    }
}

class sub8
{
    public static void main(String[] args)
    {
        int[] arr = {-5,-2,-8,4,-3,-6,-1,7,-9,-4};

        int count = 0;
        int max = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                count++;

                if(count > max)
                {
                    max = count;
                }
            }
            else
            {
                count = 0;
            }
        }

        System.out.println(max);
    }
}

