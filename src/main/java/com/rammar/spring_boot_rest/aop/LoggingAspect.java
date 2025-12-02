package com.rammar.spring_boot_rest.aop;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    //format of exection as (returnType class-name.method-name(args))
    @Before("execution(* com.rammar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.rammar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodCalled(JoinPoint jp){
        LOGGER.info("Log Method Called for "+jp.getSignature().getName());
    }

    @After("execution(* com.rammar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.rammar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodExecuted(JoinPoint jp){
        LOGGER.info("Log Method Executed for "+jp.getSignature().getName());
    }

    @AfterThrowing("execution(* com.rammar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.rammar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodCrash(JoinPoint jp){
        LOGGER.info("Log Method in case of Exception for "+jp.getSignature().getName());
    }

    @AfterReturning("execution(* com.rammar.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.rammar.spring_boot_rest.service.JobService.getAllJobs(..))")
    public void logMethodSuccess(JoinPoint jp){
        LOGGER.info("Log Method sucessfully completed "+jp.getSignature().getName());
    }

}
