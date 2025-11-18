package io.github.ysuzukibysystems.springtest.xmlapp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (ConfigurableApplicationContext cx =
                new ClassPathXmlApplicationContext("application.xml")) {

            TheBussinessLogic logic = cx.getBean(TheBussinessLogic.class);
            logic.run();
        }
    }
}
