package com.pm.miniwaf.Services;

import com.pm.miniwaf.Filters.threatType;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class WafStatService {

    private AtomicLong allowedRequest = new AtomicLong(0);
    private AtomicLong XSS_Request = new AtomicLong(0);
    private AtomicLong SQLI_Request = new AtomicLong(0);
    private AtomicLong PT_Request = new AtomicLong(0);

    public void recordAllowed(){
        allowedRequest.getAndIncrement();
    }

    public void recordBlocked(threatType type){
        switch (type){
            case SQLI -> SQLI_Request.getAndIncrement();
            case XSS -> XSS_Request.getAndIncrement();
            case PATH_TRAVERSAL -> PT_Request.getAndIncrement();
        }
    }

    public Map<String, Long> getStats(){
        long totalInspected = allowedRequest.get() + XSS_Request.get() + SQLI_Request.get() + PT_Request.get();
        long allowed = allowedRequest.get();
        long blocked = XSS_Request.get() + SQLI_Request.get() + PT_Request.get();
        long xss = XSS_Request.get();
        long sqli = SQLI_Request.get();
        long pt = PT_Request.get();



        return Map.of("totalInspected", totalInspected,
                        "allowed",allowed,
                        "blocked", blocked,
                        "xss",xss,
                        "sqli",sqli,
                        "pt",pt);
    }







}
