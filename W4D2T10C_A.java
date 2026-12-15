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