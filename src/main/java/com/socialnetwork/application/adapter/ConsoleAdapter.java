package com.socialnetwork.application.adapter;

import com.socialnetwork.application.port.ConsoleOutputPort;

public class ConsoleAdapter implements ConsoleOutputPort {

    @Override
    public void print(String line) {
        System.out.println(line);
    }
    
}
