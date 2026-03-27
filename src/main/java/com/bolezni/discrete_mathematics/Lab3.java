package com.bolezni.discrete_mathematics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Lab3 {

    public static void main(String[] args) {
        List<Integer> res = getPrimes(10);
        System.out.print(res);
    }

    static List<Integer> getPrimes(int n) {
        List<Integer> primes = new ArrayList<>();
        if (n < 2) return primes;

        primes.add(2);

        // n-1 / 2 — это верхний предел для индексов
        int m = (n - 1) / 2;

        boolean[] marked = new boolean[m + 1];

        for (int i = 1; i < m; i++) {
            for (int j = i; (i + j + 2 * i * j) <= m; j++) {
                marked[i + j + 2 * i * j] = true;
            }
        }

        for (int k = 1; k <= m; k++) {
            if (!marked[k]) {
                primes.add(2 * k + 1);
            }
        }

        return primes;
    }

    static List<Integer> sieve(int n) {
        boolean[] primes = new boolean[n + 1];
        Arrays.fill(primes, true);

        if (n >= 0) primes[0] = false;
        if (n >= 1) primes[1] = false;

        for (int i = 2; i * i < n; i++) {
            if (primes[i]) {
                for (int j = i * i; j <= n; j += i) {
                    primes[j] = false;
                }
            }

        }
        List<Integer> sieve = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (primes[i]) {
                sieve.add(i);
            }
        }
        return sieve;
    }
}
