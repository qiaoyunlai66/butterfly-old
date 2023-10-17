package com.domain.datastructure;

public class MilltimestampTest {
    public static void main(String[] args) {
        try {
            new MilltimestampTest().testMille();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void testMille() throws InterruptedException {
        long time = System.currentTimeMillis();
        Thread.sleep(2000);
        System.out.println(System.currentTimeMillis()-time);
    }
}
