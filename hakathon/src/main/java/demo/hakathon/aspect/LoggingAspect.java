package demo.hakathon.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* demo.hakathon.service.BookService.createBook(..)) || " +
              "execution(* demo.hakathon.service.BookService.updateBook(..)) || " +
              "execution(* demo.hakathon.service.BookService.patchBook(..))")
    public void BookWriteMethods() {}

    @Before("BookWriteMethods()")
    public void logMethodCall(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[LOG] Method called: " + methodName);
    }
}


