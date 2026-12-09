import java.util.*;
class Solution {
    
    void selectionSort(int[] arr) {
        // code here
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int mm=i;
            for(int j=i+1;j<n;j++){
                if(arr[mm]>arr[j]){
                    mm=j;
                }
            }
            
            if(mm!=i){
                int t=arr[i];
                arr[i]=arr[mm];
                arr[mm]=t;
            }
        }
    }
}

// Main Idea : Select the minimum element and put it in the left most place and reduce the size of the array.