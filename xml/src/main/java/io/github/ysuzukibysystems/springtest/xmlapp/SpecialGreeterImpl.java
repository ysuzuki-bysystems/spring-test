package io.github.ysuzukibysystems.springtest.xmlapp;

public class SpecialGreeterImpl implements Greeter {
    @Override
    public void hello() {
        System.out.println("Hello, hello, anybody home?");
    }
}
