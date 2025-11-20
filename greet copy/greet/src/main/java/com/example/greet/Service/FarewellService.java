package com.example.greet.Service;

import org.springframework.stereotype.Service;

@Service("farewellService")
public class FarewellService implements MessageService {

    @Override
    public String getMessage() {
        return "Goodbye from Farewell Service!";
    }
}
`