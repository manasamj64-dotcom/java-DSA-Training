package com.basics.methods;

public class Example2 {
    static int sumofNTerms(int n) {
        return (n * (n + 1)) / 2;
    }
    public static void main(String[] args) {
        // First way is to store into a variable & then print
      int sum = sumofNTerms(10);
        System.out.println(sum);
        // Second way is to directly print it
        System.out.println(sumofNTerms(100));

    }


}
