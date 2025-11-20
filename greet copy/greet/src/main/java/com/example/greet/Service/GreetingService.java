package com.example.greet.Service;

import org.springframework.stereotype.Service;

@Service("greetingService")
public class GreetingService implements MessageService {

    @Override
    public String getMessage() {
        return "Hello from Greeting Service!";
    }
}
