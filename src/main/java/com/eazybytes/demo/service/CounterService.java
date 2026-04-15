package com.eazybytes.demo.service;

import org.springframework.stereotype.Service;

@Service
public class CounterService {

    private int count = 0;

    public int increment() {
        return ++count;
    }

    public int getCount() {
        return count;
    }
}