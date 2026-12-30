package tn.esprit.autoloc.config;

import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

// TP 01 : journalisation des méthodes de la couche service
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // Pointcut : toutes les méthodes de toutes les classes du package service
    @Pointcut("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void methodesService() {
        // pas de corps : sert seulement à nommer l'expression du pointcut
    }

    // AVANT la méthode : nom + valeurs des paramètres
    @Before("methodesService()")
    public void logAvant(JoinPoint joinPoint) {
        log.info("[AVANT] {} - paramètres : {}", nomMethode(joinPoint), Arrays.toString(joinPoint.getArgs()));
    }

    // APRÈS la méthode, dans tous les cas (comme un finally)
    @After("methodesService()")
    public void logApres(JoinPoint joinPoint) {
        log.info("[APRES] {} - exécution terminée", nomMethode(joinPoint));
    }

    // APRÈS un retour normal : accès à la valeur retournée
    @AfterReturning(pointcut = "methodesService()", returning = "resultat")
    public void logRetour(JoinPoint joinPoint, Object resultat) {
        log.info("[RETOUR] {} - a retourné : {}", nomMethode(joinPoint), resultat);
    }

    private String nomMethode(JoinPoint joinPoint) {
        return joinPoint.getSignature().getDeclaringType().getSimpleName() + "." + joinPoint.getSignature().getName();
    }
}
