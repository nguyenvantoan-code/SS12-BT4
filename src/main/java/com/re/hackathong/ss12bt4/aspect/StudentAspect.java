package com.re.hackathong.ss12bt4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class StudentAspect {
    private static final Logger logger = LoggerFactory.getLogger(StudentAspect.class);

    @Before("execution(* com.re.hackathong.ss12bt4.controller.StudentController.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        logger.info(">>> @Before: Entering method: {} with args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(pointcut = "execution(* com.re.hackathong.ss12bt4.service.StudentService.*(..))",
            throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        logger.warn(">>> @AfterThrowing: Exception in method: {} - Exception: {}",
                joinPoint.getSignature().getName(),
                exception.getMessage());
    }

    @Around("execution(* com.re.hackathong.ss12bt4.controller.StudentController.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long elapsedTime = System.currentTimeMillis() - start;

            logger.info(">>> @Around: Method: {} executed in {} ms",
                    joinPoint.getSignature().getName(),
                    elapsedTime);

            return result;
        } catch (Exception e) {
            long elapsedTime = System.currentTimeMillis() - start;
            logger.error(">>> @Around: Method: {} threw exception after {} ms",
                    joinPoint.getSignature().getName(),
                    elapsedTime);
            throw e;
        }
    }
}

