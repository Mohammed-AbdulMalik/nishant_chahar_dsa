public class lecture9 {
    static void reverseArr(int[] arr){
        int si=0;
        int ei=arr.length-1;
        while(si<ei){
            int temp=arr[si];
            arr[si]=arr[ei];
            arr[ei]=temp;
            si++;
            ei--;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }

    static void sumArr(int[] arr){
        int sum=0;
        for(int i=0;i< arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
    }

    static void maxArr(int[] arr){
        int max= Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }

        }
        System.out.println(max);
    }

    static void minArr(int[] arr){
        int min= Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }

        }
        System.out.println(min);
    }
    public static void main(String args[]){
        int[] arr={1,2,3,4,5,6};
        reverseArr(arr);

        sumArr(arr);
        maxArr(arr);
        minArr(arr);
    }
}
