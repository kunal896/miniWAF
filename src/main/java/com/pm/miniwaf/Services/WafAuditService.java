package com.pm.miniwaf.Services;

import com.pm.miniwaf.Filters.threatType;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class WafAuditService {
    private static final Logger logger = LoggerFactory.getLogger(WafAuditService.class);


    public void logBlockedRequest(HttpServletRequest request, threatType type){
        logger.info("Incoming request");
        logger.warn("Threat Detected");

        logger.warn("Client IP: {} | Method: {} | Query: {} | URI: {} | Threat: {} | Action: BLOCKED | Status: 403 ",request.getRemoteAddr(),
                request.getMethod(),request.getQueryString(),request.getRequestURI(),type);

        System.out.println(System.getProperty("user.dir"));
    }
}
