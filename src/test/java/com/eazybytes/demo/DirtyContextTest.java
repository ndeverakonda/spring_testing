package com.eazybytes.demo;

import com.eazybytes.demo.service.CounterService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// try commenting @DirtiesContext to see failure
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class DirtyContextTest {

    @Autowired
    private CounterService counterService;

    @Test
    void test1() {
        counterService.increment();
        Assertions.assertEquals(1, counterService.getCount());
    }

    @Test
    void test2() {
        // Without @DirtiesContext this will fail (count becomes 2)
        Assertions.assertEquals(0, counterService.getCount());
    }
}