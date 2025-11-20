package com.example.greet.Controller;

import com.example.greet.Service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    private final MessageService messageService;

    @Autowired
    public MessageController(@Qualifier("greetingService") MessageService messageService) {
        this.messageService = messageService;
    }
    
    @Autowired
    @Qualifier("farewellService")
    private MessageService farewellService;
    
    @GetMapping("/greet")
    public String greet() {
        return messageService.getMessage();
    }

    @GetMapping("/farewell")
    public String farewell() {
        return farewellService.getMessage();
    }
}

   