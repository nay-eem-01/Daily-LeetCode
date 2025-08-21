package com.practice.SearchingAlgorithm;

public  class BinarySearchLoop {
    public static int search (int [] arr,int val, int beg, int end){

        while (beg <= end){
           int  mid = beg + (end -beg)/2;
            if (arr[mid] == val){
                return mid;
            } else if (arr[mid] > val) {
                end = mid -1;
            }else {
                beg = mid+1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5,6,7,8};
        System.out.println("The value 7 is founded on position : " + BinarySearchLoop.search(arr,7,0, arr.length));
    }
}
