//Given an array of integers nums and an integer target, return indices of the
// two numbers such that they add up to target.
public class Two_Sum {
    public static void main(String []args){
     Two_Sum obj=new Two_Sum();
     int []array = {2,7,11,15};
     int target = 9;
     int []res=new int[2];
     res = obj.sum(array,target);
     System.out.println("Indices add up to target are:");
     for(int i=0;i<2;i++) {
         System.out.print(res[i]+" ");
     }
    }
    public static int[] sum(int[] arr, int target){
        int[] a=new int[2];
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length-1;j++){
                if(arr[i]+arr[j]==target){
                    a[0]=i;
                    a[1]=j;
                }

            }
        }
        return a;
    }
}
