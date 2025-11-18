package io.github.ysuzukibysystems.springtest.anonapp;

import org.springframework.stereotype.Component;

@Component("special-greeter")
public class SpecialGreeterImpl implements Greeter {
    @Override
    public void hello() {
        System.out.println("Hello, hello, anybody home?");
    }
}
