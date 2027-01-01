//running sum of 1D array
class Main{
  public int[] oneDarray(int[] nums){
    int[] result= new int[nums.length];
    int sum=0;
    for(int i=0;i<nums.length;i++){
      for(int j=i+1;j<nums.length;j++){
        sum=sum+nums[i];
        result[i]=sum;
      }
      return result[i];
  }
}
