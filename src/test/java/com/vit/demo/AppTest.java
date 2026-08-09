package com.vit.demo;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {
    @Test
    public void testAdd() {
        int expected = 5;
        int actual = App.add(2, 3);
        System.out.println("TEST PASSED: App.add(2, 3) returned " + actual);
        assertEquals(expected, actual);
    }
}
