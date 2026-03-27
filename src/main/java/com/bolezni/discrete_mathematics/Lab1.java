package com.bolezni.discrete_mathematics;

import java.util.ArrayList;
import java.util.List;

public class Lab1 {
    public static void main(String[] args) {
        List<List<Integer>> combinations = new ArrayList<>();
        backTracking(new int[] {1,2,3}, new ArrayList<>(), combinations, 0);
        System.out.println(combinations);
    }

    private static void backTracking(int[] array, List<Integer> list, List<List<Integer>> res, int index){
        if(!list.isEmpty()){
            res.add(new ArrayList<>(list));
        }

        for(int i = index; i < array.length; i++){
            list.add(array[i]);
            backTracking(array, list, res, i+1);
            list.remove(list.size()-1);
        }
    }
}
