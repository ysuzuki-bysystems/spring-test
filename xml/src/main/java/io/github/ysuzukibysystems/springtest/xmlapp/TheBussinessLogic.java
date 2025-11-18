package io.github.ysuzukibysystems.springtest.xmlapp;

public class TheBussinessLogic implements Runnable {
    private Greeter greeter;

	public Greeter getGreeter() {
		return greeter;
	}

	public void setGreeter(Greeter greeter) {
		this.greeter = greeter;
	}

    @Override
    public void run() {
        this.greeter.hello();
    }
}
