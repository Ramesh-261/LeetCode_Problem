import java.util.*;
//import java.io.*;
class Solution {
    public static int countPairs(List<Integer> nums, int target) {
        int cnt = 0;
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {  // FIXED
                if (nums.get(i) + nums.get(j) < target) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
    public static void main(String[] args){
        List<Integer> list=new ArrayList<Integer>();
        list.add(-1);//1,1,2,3,1
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(1);
        int tar=2;
        System.out.println(countPairs(list,tar));
    }
}