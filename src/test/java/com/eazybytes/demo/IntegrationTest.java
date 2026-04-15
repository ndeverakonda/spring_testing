package com.eazybytes.demo;

import com.eazybytes.demo.service.CounterService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class IntegrationTest {

    @Autowired
    private CounterService counterService;

    @Test
    void testServiceWorks() {
        int value = counterService.increment();
        Assertions.assertEquals(1, value);
    }
}