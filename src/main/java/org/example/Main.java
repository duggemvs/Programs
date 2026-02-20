package org.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5,6,7,8);
        int sum = integerList.stream().mapToInt(Integer::intValue).sum();
        System.out.println("sum = " +sum);
        double average = integerList.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println("average = " +average);
        int max = integerList.stream().mapToInt(Integer::intValue).max().getAsInt();
        System.out.println("max = " +max);
        int min = integerList.stream().mapToInt(Integer::intValue).min().getAsInt();
        System.out.println("min = " + min);
        int secondmax = integerList.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("second max is " + secondmax);
        int secondmin = integerList.stream().sorted().skip(1).findFirst().get();
        System.out.println("second min is "+ secondmin);
        List<Integer> nonduplicate  = integerList.stream().distinct().toList();
        System.out.println(nonduplicate);
        int sumofsquaresofoddnums = integerList.stream().filter(n->n%2!=0).mapToInt(n->n*n).sum();
        System.out.println("sum of squares of odd numbers is " +sumofsquaresofoddnums);



    }
}