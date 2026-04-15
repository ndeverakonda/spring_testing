package com.eazybytes.demo;

import com.eazybytes.demo.service.CounterService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DirtyContextFailTest {

    @Autowired
    private CounterService counterService;

    @Test
    void test1() {
        counterService.increment();
        Assertions.assertEquals(1, counterService.getCount());
    }

    @Test
    void test2() {
        // Fails because state is shared
        Assertions.assertEquals(0, counterService.getCount());
    }
}