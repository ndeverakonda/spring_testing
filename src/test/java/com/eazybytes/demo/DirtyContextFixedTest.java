package com.eazybytes.demo;

import com.eazybytes.demo.service.CounterService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class DirtyContextFixedTest {

    @Autowired
    private CounterService counterService;

    @Test
    void test1() {
        counterService.increment();
        Assertions.assertEquals(1, counterService.getCount());
    }

    @Test
    void test2() {
        // Passes because context is reset
        Assertions.assertEquals(0, counterService.getCount());
    }
}