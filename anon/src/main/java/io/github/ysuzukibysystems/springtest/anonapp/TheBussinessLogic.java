package io.github.ysuzukibysystems.springtest.anonapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class TheBussinessLogic implements Runnable {
    @Qualifier("greeter")
    @Autowired
    private Greeter greeter;

    @Override
    public void run() {
        this.greeter.hello();
    }
}
