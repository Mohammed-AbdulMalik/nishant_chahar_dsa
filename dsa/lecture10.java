public class lecture10 {
    static void reverseArr(int[] arr,int si,int ei){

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

/*
    static void rotateArr(int[] arr,int k){
        for(int t=1;t<=k;t++){
            int ei=arr[arr.length-1];
            for(int i=arr.length-1;i>0;i--){
                arr[i]=arr[i-1];
            }
            arr[0]=ei;
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }

 */

    static void rotateArr(int[] arr,int k){
        k=k%arr.length;
        reverseArr(arr,0,arr.length-1);
        reverseArr(arr,0,k-1);
        reverseArr(arr,k,arr.length-1);

    }

    static void countGreater(int carr[]){
        int max= Integer.MIN_VALUE;
        int count=0;
        for(int i=0;i<carr.length;i++){
            if(carr[i]>max){
                max=carr[i];
            }
        }
        for(int i=0;i< carr.length;i++){

            if(carr[i]==max){
                count++;
            }
        }
        System.out.println(carr.length-count);
    }

    static void addArr(int[] arr, int k){
        int count=0;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==k){
                   count+=1;
                }
            }
        }
        System.out.println(count);
    }



    public static void main(String args[]){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
//        reverseArr(arr,4,8);
//        rotateArr(arr,10);
//        int[] carr = {2,4,5,6,7,7};
//        countGreater(carr);
        int[] narr= {3,5,2,7,5};
        addArr(narr,8);









    }
}
