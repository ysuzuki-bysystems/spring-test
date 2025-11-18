package io.github.ysuzukibysystems.springtest.xmlapp;

import org.aspectj.lang.ProceedingJoinPoint;

public class LoggingAspect {
    public Object around(ProceedingJoinPoint p) throws Throwable {
        System.out.println("START " + p.getSignature());
        try {
            Object result = p.proceed();
            System.out.println("OK");
            return result;
        } catch (Throwable t) {
            System.out.println("ERR " + t);
            throw t;
        }
    }
}
