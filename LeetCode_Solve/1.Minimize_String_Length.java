package LeetCode_Solve;

import java.util.HashSet;

class A{
    public static void main (String args[]){

    String s="aaabbcd";

    char[] arr = s.toCharArray();

    HashSet <Character> str=new HashSet<>();
    for(int i=0;i<arr.length;i++){
   str.add(arr[i]);

    }
    System.out.println(str.size());
    }
}