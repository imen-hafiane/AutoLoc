package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

// TP 02 : mesure du temps d'exécution des méthodes de la couche service
@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    // @Around enveloppe la méthode : c'est l'aspect qui décide quand l'exécuter (proceed)
    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();

        Object resultat = joinPoint.proceed();   // exécution de la vraie méthode

        long duree = System.currentTimeMillis() - debut;
        String methode = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();

        if (duree > SEUIL_MS) {
            log.warn("[PERF] {} est LENTE : {} ms (seuil {} ms)", methode, duree, SEUIL_MS);
        } else {
            log.info("[PERF] {} exécutée en {} ms", methode, duree);
        }
        return resultat;                          // on renvoie le résultat de la méthode interceptée
    }
}
