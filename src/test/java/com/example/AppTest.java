package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test
    public void testAdd() {
        App obj = new App();
        assertEquals(5, obj.add(2, 3));
    }
}