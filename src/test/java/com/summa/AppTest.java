package com.summa;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {
    @Test
    public void testAdd(){
        App app = new App();
        assertEquals(3,app.add(1,2));
    }
}