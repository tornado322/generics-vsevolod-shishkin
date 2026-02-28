package com.pairs;

public class PairRunner {
    public static void runTest() {
        Pair<Integer, String> age = new Pair<>(10, "Петров");
        Pair<Double, Double> point = new Pair<>(10.6, 12.3);

        System.out.println(age.getSecond());
        age.setSecond("Иванов");
        System.out.println(age.getSecond());

        System.out.println(point.getFirst());
        point.setFirst(8d);
        System.out.println(point.getFirst());
    }
}
