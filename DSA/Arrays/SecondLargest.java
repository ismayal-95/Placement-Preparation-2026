class SecondLargest {
    public int SecondLargest(int[] arr) {
        // code here
        int large=arr[0];
        int seclarge=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>large){
                
                seclarge=large;
                large=arr[i];
            }
            else if(arr[i]<large){
                if(arr[i]>seclarge)
                    seclarge=arr[i];
            }
            
        }
        return seclarge;
    }
}