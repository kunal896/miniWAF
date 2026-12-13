package com.pm.miniwaf.Filters;

import com.pm.miniwaf.Services.WafAuditService;
import com.pm.miniwaf.Services.WafStatService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Map;

@Component
public class WAFfilter extends OncePerRequestFilter {

    private final RuleEngineWAF ruleEngineWAF;
    private final boolean enabled;
    private final WafAuditService wafAuditService;
    private final WafStatService wafStatService;

    public WAFfilter(RuleEngineWAF ruleEngineWAF, @Value("${waf.enabled}") boolean enabled, WafAuditService wafAuditService, WafStatService wafStatService) {
        this.ruleEngineWAF = ruleEngineWAF;
        this.enabled = enabled;
        this.wafAuditService = wafAuditService;
        this.wafStatService = wafStatService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       if(enabled){
           Map<String,String[]> parameterMap = request.getParameterMap();

           threatType check = ruleEngineWAF.ruleCheck(parameterMap, request.getRequestURI());

           if(check!=threatType.NONE) {
               wafAuditService.logBlockedRequest(request,check);
               response.sendError(403, "bad boy");
               wafStatService.recordBlocked(check);
               return;
           }

           if (!request.getRequestURI().equals("/api/waf/stats")) {
               wafStatService.recordAllowed();
           }

           filterChain.doFilter(request,response);

       }else{
           filterChain.doFilter(request,response);
       }
    }



}

//this is the filter, it sees bad stuff and says bad boy that's all
//so i activate filter now
