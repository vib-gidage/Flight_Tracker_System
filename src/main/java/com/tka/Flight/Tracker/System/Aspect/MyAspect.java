package com.tka.Flight.Tracker.System.Aspect;

import java.time.LocalDateTime;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyAspect {
	
	@Before(" execution(* com.tka.Flight.Tracker.System.Controller.*.*(..))")
	public void LogBefore() {
		System.err.println("Executing before method");
		LocalDateTime now = LocalDateTime.now();
		System.err.println("Current Time : "+now);
	}
	
	@After(" execution(* com.tka.Flight.Tracker.System.Controller.*.*(..))")
	public void LogAfter() {
		System.err.println("Executing After method");
		LocalDateTime now = LocalDateTime.now();
		System.err.println("Current Time : "+now);
	}

}
