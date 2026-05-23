package com.tecsup.aspect;

import com.tecsup.model.AuditoriaLog;
import com.tecsup.repository.AuditoriaLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditoriaAspect {

    private final AuditoriaLogRepository auditoriaLogRepository;

    public AuditoriaAspect(AuditoriaLogRepository auditoriaLogRepository) {
        this.auditoriaLogRepository = auditoriaLogRepository;
    }

    @AfterReturning("execution(* com.tecsup.service.impl.*.guardar(..)) || " +
            "execution(* com.tecsup.service.impl.*.actualizar(..)) || " +
            "execution(* com.tecsup.service.impl.*.eliminar(..)) || " +
            "execution(* com.tecsup.service.impl.PedidoServiceImpl.registrarPedido(..))")
    public void registrarAuditoria(JoinPoint joinPoint) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String usuario = "ANONIMO";

        if (authentication != null && authentication.isAuthenticated()) {
            usuario = authentication.getName();
        }

        AuditoriaLog log = new AuditoriaLog();
        log.setAccion(obtenerAccion(joinPoint.getSignature().getName()));
        log.setMetodo(joinPoint.getSignature().toShortString());
        log.setFecha(LocalDateTime.now());
        log.setUsuario(usuario);

        auditoriaLogRepository.save(log);
    }

    private String obtenerAccion(String metodo) {
        if (metodo.contains("guardar")) {
            return "REGISTRO";
        } else if (metodo.contains("actualizar")) {
            return "ACTUALIZACION";
        } else if (metodo.contains("eliminar")) {
            return "ELIMINACION";
        } else if (metodo.contains("registrarPedido")) {
            return "REGISTRO_PEDIDO";
        }
        return "ACCION";
    }
}