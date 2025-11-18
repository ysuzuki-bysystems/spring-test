package io.github.ysuzukibysystems.springtest.anonapp;

import org.springframework.stereotype.Component;

@Component("greeter")
public class GreeterImpl implements Greeter {
    private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

    @Override
    public void hello() {
        System.out.println("Hello, " + this.name);
    }
}
