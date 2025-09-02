package Sorting;

import java.util.ArrayList;
import java.util.Collections;

public class Bucket_sort {
    static void bucket(float[] arr){
        int n  = arr.length;
        ArrayList<Float>[] buckets = new ArrayList[n];
        // create empty buckets
        for (int i = 0; i < n; i++) {
            buckets[i] = new ArrayList<Float>();
        }
        // add elements  to buckets
        for (int i = 0; i < n; i++) {
            int bucketIndex = (int)arr[i] * n;
            buckets[bucketIndex].add(arr[i]);
        }
        //sort each bucket individually
        for (int i = 0; i < buckets.length; i++) {
           Collections.sort(buckets[i]);
        }
        //merge all buckets
        int idx = 0;
        for (int i = 0; i < buckets.length; i++) {
           ArrayList<Float> currBucket = buckets[i];
            for (int j = 0; j < currBucket.size(); j++) {
                arr[idx++] = currBucket.get(j);
            }
        }
    }
    public static void main(String[] args) {
       float[] arr ={0.5f,0.4f,0.3f,0.2f,0.1f};
       bucket(arr);
       for(float val : arr){
           System.out.print(val + " ");
       }
    }
}
