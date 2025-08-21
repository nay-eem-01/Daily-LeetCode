package com.practice.SearchingAlgorithm;

public class BinarySearchRecursive {
    public static int search (int [] arr,int val, int beg, int end){

        if (beg<=end){

            int mid = beg + (end -beg)/2;
            if (arr[mid] == val){
                return mid;
            } else if (arr[mid]> val) {
                return search(arr,val,0,mid-1);

            }else {
                return search(arr, val,mid+1, end);
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8};
        System.out.println("Binary Searching using Recursion\n");
        System.out.println("The value 2 is founded on position : " + BinarySearchRecursive.search(arr,2,0, arr.length));
    }
}
