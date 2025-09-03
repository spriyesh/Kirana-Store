package com.Pratyagra.User_Service.Aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.util.StopWatch;

import java.util.Timer;

@Aspect
public class LoggingAspect {
    @Around("@within(org.springframework.web.bind.annotation.RestController)")
    public Object logging(ProceedingJoinPoint pj) throws Throwable {
        StopWatch stopWatch = new StopWatch();
        System.out.println("Entering the method for execution.");
        stopWatch.start();
        Object result = null;
        try {
            result = pj.proceed();
        }catch(Throwable e){
            System.out.println("Exception occurred in ->"+pj.getSignature());
            throw e;
        }finally{
            stopWatch.stop();
            System.out.println("Getting out of the method with execution time-"+stopWatch.getTotalTimeMillis());
        }
        return result;
    }
}
