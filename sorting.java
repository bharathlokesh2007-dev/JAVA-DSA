class main
{
    public static void main(String[] args) {
        int[] arr = {5,3,8,2,1};
        for(int i =0; i < arr.length-1;i++)
        {
            for(int j =0; j < arr.length-1-i;j++)
            {
                if(arr[j] > arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int i = 0 ; i < arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}

class main1 {
    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11};

        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

class main3
{
    public static void main(String[] args) {
        int[] arr = {5,3,4,1,2};
        for(int i = 1; i < arr.length;i++)
        {
            int k = arr[i];
            int j = i - 1;
            while(j >= 0 && arr[j] >k)
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = k;
        }
        for(int num:arr)
        {
            System.out.println(num+" ");
        }
    }
}

clas