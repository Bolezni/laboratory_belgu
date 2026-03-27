package com.bolezni.discrete_mathematics;

public class Lab2 {
    public static void main(String[] args) {
        int n = 4;
       int res = GrayCode.toGray(4);
        System.out.println(res);
        int res2 = GrayCode.fromGray(res);
        System.out.println(res2);
    }

    static class GrayCode {
        static int toGray(int n) {
            //сдвигаем на один бит и меняем на противоположный XOR
            return n ^ (n >> 1);
        }

        static int fromGray(int g) {
            int n = 0;
            while (g > 0) {
                //XOR
                n ^= g;
                //Сдвигаем вправо
                g >>= 1;
            }
            return n;
        }
    }

    static String toBinary(int n, int bits) {
        return String.format("%" + bits + "s", Integer.toBinaryString(n)).replace(' ', '0');
    }
}
