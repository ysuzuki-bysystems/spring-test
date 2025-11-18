package io.github.ysuzukibysystems.springtest.anonapp;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Around("execution(* io.github.ysuzukibysystems.springtest.anonapp.Greeter.*(..))")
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
