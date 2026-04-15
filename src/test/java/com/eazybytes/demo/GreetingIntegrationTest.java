package com.eazybytes.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "app.name=TestApp",
        "app.version=1.0"
})
class PropertyTest {

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String version;

    @Test
    void testProperties() {
        Assertions.assertEquals("TestApp", appName);
        Assertions.assertEquals("1.0", version);
    }
}