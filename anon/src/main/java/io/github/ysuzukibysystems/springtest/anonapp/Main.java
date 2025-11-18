package io.github.ysuzukibysystems.springtest.anonapp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

public class Main {
    @Configuration
    @ComponentScan("io.github.ysuzukibysystems.springtest.anonapp")
    @EnableAspectJAutoProxy
    public static class Config {
    }

    public static void main(String[] args) {
        try (ConfigurableApplicationContext cx = new AnnotationConfigApplicationContext(Config.class)) {
            TheBussinessLogic logic = cx.getBean(TheBussinessLogic.class);
            logic.run();
        }
    }
}
