import java.util.HashMap;

class Prefix1
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3};
        int k = 3;

        HashMap<Integer,Integer> map = new HashMap<>();

        map.put(0,1);

        int sum = 0;
        int count = 0;

        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];

            if(map.containsKey(sum-k))
            {
                count += map.get(sum-k);
            }

            map.put(sum,map.getOrDefault(sum,0)+1);
        }

        System.out.println(count);
    }
}

import java.util.HashSet;

class Prefix2
{
    public static void main(String[] args)
    {
        int[] arr = {4,2,-3,1,6};

        HashSet<Integer> set = new HashSet<>();

        int sum = 0;
        boolean found = false;

        set.add(0);

        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];

            if(set.contains(sum))
            {
                found = true;
                break;
            }

            set.add(sum);
        }

        System.out.println(found);
    }
}

class Prefix3
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,1,1,1,1};
        int k = 3;
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int max = 0;
        map.put(0,-1);
        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
            if(map.containsKey(sum-k))
            {
                int length = i-map.get(sum-k);
                if(length > max)
                {
                    max = length;
                }
            }
            if(!map.containsKey(sum))
            {
                map.put(sum,i);
            }
        }
        System.out.println(max);
    }
}


class Prefix4
{
    public static void main(String[] args)
    {
        int[] arr = {4,5,0,-2,-3,1};
        int k = 5;
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int count = 0;
        map.put(0,1);
        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
            int rem = ((sum%k)+k)%k;
            if(map.containsKey(rem))
            {
                count += map.get(rem);
            }
            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        System.out.println(count);
    }
}


class Prefix5
{
    public static void main(String[] args)
    {
        int[] arr = {0,1,0,1,1,0,0};
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int max = 0;
        map.put(0,-1);
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 0)
            {
                sum--;
            }
            else
            {
                sum++;
            }
            if(map.containsKey(sum))
            {
                int length = i-map.get(sum);
                if(length > max)
                {
                    max = length;
                }
            }
            else
            {
                map.put(sum,i);
            }
        }
        System.out.println(max);
    }
}