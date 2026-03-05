package com.org.rhbapplication.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

	private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

	@Around("execution(* com.org.rhbapplication.controller..*(..))")
	public Object logRequestResponse(ProceedingJoinPoint joinPoint) throws Throwable {
		log.info("Request to: {} with args={}", joinPoint.getSignature(), joinPoint.getArgs());
		Object result = joinPoint.proceed();
		log.info("Response from: {} result={}", joinPoint.getSignature(), result);
		return result;
	}
}