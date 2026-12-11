package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // Toutes les méthodes des classes du package services
    private static final String SERVICE_METHODS = "execution(* tn.esprit.autoloc.services.*.*(..))";

    @Before(SERVICE_METHODS)
    public void logAvant(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("[LOGGING][BEFORE] Méthode appelée : {}", methode);
        log.info("[LOGGING][BEFORE] Paramètres : {}", args.length == 0 ? "aucun" : Arrays.toString(args));
    }

    @After(SERVICE_METHODS)
    public void logApres(JoinPoint joinPoint) {
        log.info("[LOGGING][AFTER] Fin d'exécution de la méthode : {}", joinPoint.getSignature().getName());
    }
}
