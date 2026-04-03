package cn.example.audit.starter.mvc.aspect;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import cn.example.core.audit.annotation.AuditLog;
import cn.example.core.audit.dto.AuditLogDTO;
import cn.example.core.user.security.SecurityContextAdapter;
import cn.example.logic.service.audit.service.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Aspect
@Slf4j
@RequiredArgsConstructor
public class AuditLogAspect {

    private final AuditService service;
    private final SecurityContextAdapter securityAdapter;

    @Around("@annotation(auditLog)")
    public Object around(ProceedingJoinPoint joinPoint, AuditLog auditLog) throws Throwable {
        long beginTime = System.currentTimeMillis();
        Object result = joinPoint.proceed(); // 执行业务逻辑
        long time = System.currentTimeMillis() - beginTime;

        // 异步保存日志（交由 service-audit 的 @Async 方法处理）
        publishLog(joinPoint, auditLog, time);

        return result;
    }

    private void publishLog(ProceedingJoinPoint joinPoint, AuditLog auditLog, long time) {

        String module = auditLog.module();
        String type = auditLog.type();
        String content = auditLog.content();

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();

        AuditLogDTO dto = new AuditLogDTO();
//        dto.setOperation(auditLog.value());
        dto.setMethod(signature.getDeclaringTypeName() + "." + signature.getName());
        dto.setParams(Arrays.toString(joinPoint.getArgs()));
        dto.setExecutionTime(time);
        dto.setIp(request.getRemoteAddr());
        if (securityAdapter.isAuthenticated()) {
            dto.setUserId(securityAdapter.getCurrentUserId());
        } else {
            dto.setUserId(0L); // 匿名或系統操作
        }
        dto.setCreateTime(LocalDateTime.now());

        service.record(dto);
    }
}
