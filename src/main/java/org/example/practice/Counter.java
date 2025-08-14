package org.example.practice;

public class Counter implements CounterMBean {

    private int count = 0;

    @Override
    public void increment() {
        count++;
    }

    @Override
    public void reset() {
        count = 0;
    }

    @Override
    public void printCount() {
        System.out.println("count: " + count);
    }
}
