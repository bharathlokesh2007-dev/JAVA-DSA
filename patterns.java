
import java.net.Socket;
import java.util.Arrays;

class main
{
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int j = arr.length-1;
        for(int i = 0;i<=arr.length/2;i++)
        {
            int temp = arr[i];
            arr[i] = arr[j-i];
            arr[j-i] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}

class main1{
    public static void main(String[] args) {
        String s = "madam";

        int i = 0;
        int j = s.length() - 1;

        boolean flag = true;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                flag = false;
                break;
            }
            i++;
            j--;
        }

        if (flag)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}


class main2
{
    public static void main(String[] args)
    {
        int arr[] = {1,2,4,5,6,8,9};
        int target = 10;
        int i=0;
        int j= arr.length-1;
        int sum =0;
        while(i<j)
        {
            sum = arr[i]+arr[j];
            if(sum == target)
            {
                System.out.println(arr[i]+" "+arr[j]);

            }
            else if(sum < target)
            {
                i++;
            }
            else
            {
                j--;
            }
        }
    }
}

class main3
{
    public static void main(String[] args) {
        int arr[] ={1,1,2,2,3,4,4,5,5,6,6,7,8,8,9,9};
        int count =1;
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]== arr[i+1])
            {
                count++;
            }
        }
        System.out.println(count);
    }
}

class main4
{
    public static void main(String[] args) {
        int arr[] ={0,1,0,3,1,2};
        int ind = 0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=0)
            {
                int temp = arr[i];
                arr[i] = arr[ind];
                arr[ind] = temp;
                ind++;
            }
        }
        for(int i =0;i<arr.length-1;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}