package com.example.bai4.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.bai4.controller..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        // Log thông tin trước khi vào controller.
        logger.info("Vào controller: {} | args={}", joinPoint.getSignature().getName(), joinPoint.getArgs());
    }

    @AfterThrowing(pointcut = "execution(* com.example.bai4.service..*(..))", throwing = "exception")
    public void logAfterServiceThrowing(JoinPoint joinPoint, Throwable exception) {
        // Log WARN khi service ném lỗi, đúng yêu cầu bài tập.
        logger.warn("Service lỗi tại {}: {}", joinPoint.getSignature().getName(), exception.getMessage());
    }

    @Around("execution(* com.example.bai4.controller..*(..))")
    public Object measureControllerTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long end = System.currentTimeMillis();
            // Đo thời gian xử lý controller để xem request chạy bao lâu.
            logger.info("Thời gian thực thi {}: {} ms", joinPoint.getSignature().getName(), (end - start));
        }
    }
}

