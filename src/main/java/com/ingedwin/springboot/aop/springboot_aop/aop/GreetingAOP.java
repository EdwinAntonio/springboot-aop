package com.ingedwin.springboot.aop.springboot_aop.aop;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GreetingAOP {

    /*
     * Tener en cuenta que una vez asignemos un Aspect, para que spring pueda hacer referencia
     * a nuestro aspecto, hay que declararlo como un componente más, ya que si no lo hacemos 
     * Spring nunca va a reconocer nuestros aspects
     */

    Logger logger = LoggerFactory.getLogger(this.getClass());

    /*
     * Un JoinPoint es la union de un Aspecto cuando se manda a llamar un metodo de donde queramos
     * ejerces una accion con el Aspect, es lo que los une con su comportamiento
     * 
     * La expresion regular que va dentro de un @Before o un @After son los componentes a los cuales
     * ese metodo le aplicara lo que se encuentra dentro del metodo, ya sea antes de que se 
     * ejecuten alguno de los componentes que especifiquemos en la notacion o despues
     * 
     * Cabe aclarar que siempre se debe de iniciar con execution(...) para especificar la exp reg
     * de donde estaremos ejerciendo estas acciones 
     * 
     * El * antes del path significa que va a retornar un valor de cualquier tipo
     */

    @Before("execution(* com.ingedwin.springboot.aop.springboot_aop.interfaces.GreetingService.sayHello(..))")
    public void loggerBefore(JoinPoint joinPoint){
        String metod = joinPoint.getSignature().getName();
        String arg = Arrays.toString(joinPoint.getArgs());
        
        logger.info("Antes: "+ metod + " con los argumentos "+arg);
    }

    @After("execution(* com.ingedwin.springboot.aop.springboot_aop.interfaces.GreetingService.*)")
    public void loggerAfter(JoinPoint joinPoint){
        String metod = joinPoint.getSignature().getName();
        String arg = Arrays.toString(joinPoint.getArgs());
        
        logger.info("Despues: "+ metod + " con los argumentos "+arg);
    }

    @AfterThrowing("execution(* com.ingedwin.springboot.aop.springboot_aop.interfaces.GreetingService.sayHello(..))")
    public void loggerAfterThrowing(JoinPoint joinPoint){
        String metod = joinPoint.getSignature().getName();
        String arg = Arrays.toString(joinPoint.getArgs());
        
        logger.info("Despues: "+ metod + " con los argumentos "+arg);
    }

    @AfterReturning("execution(* com.ingedwin.springboot.aop.springboot_aop.interfaces.GreetingService.sayHello(..))")
    public void loggerAfterReturning(JoinPoint joinPoint){
        String metod = joinPoint.getSignature().getName();
        String arg = Arrays.toString(joinPoint.getArgs());
        
        logger.info("Despues: "+ metod + " con los argumentos "+arg);
    }
}
