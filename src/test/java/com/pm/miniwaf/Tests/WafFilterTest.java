package com.pm.miniwaf.Tests;

import com.pm.miniwaf.Filters.RuleEngineWAF;
import com.pm.miniwaf.Filters.WAFfilter;
import com.pm.miniwaf.Filters.threatType;
import com.pm.miniwaf.Services.WafAuditService;
import com.pm.miniwaf.Services.WafStatService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class WafFilterTest {

    private RuleEngineWAF ruleEngineWAF;
    private WafAuditService wafAuditService;
    private WafStatService wafStatService;

    @BeforeEach
    void setUp(){
        ruleEngineWAF = mock( RuleEngineWAF.class);
        wafAuditService = mock( WafAuditService.class);
        wafStatService = new WafStatService();
    }

    MockHttpServletRequest request = new MockHttpServletRequest("GET","/demo");
    MockHttpServletResponse response = new MockHttpServletResponse();
    FilterChain chain = mock(FilterChain.class);


    @Test
    void noThreat() throws ServletException, IOException {
        WAFfilter filter = new WAFfilter(
                ruleEngineWAF, true, wafAuditService, wafStatService);

        when(ruleEngineWAF.ruleCheck(anyMap(), anyString()))
                .thenReturn(threatType.NONE);

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);

        assertEquals(1L, wafStatService.getStats().get("allowed"));
    }

    @Test
    void threatDetected() throws ServletException, IOException {
        WAFfilter waFfilter = new WAFfilter(ruleEngineWAF,true,wafAuditService,wafStatService);

        when(ruleEngineWAF.ruleCheck(anyMap(),anyString())).thenReturn(threatType.XSS);

        waFfilter.doFilter(request,response,chain);

        verify(chain,never()).doFilter(request,response);
        assertEquals(403,response.getStatus());

        verify(wafAuditService).logBlockedRequest(request,threatType.XSS);

        assertEquals(1L, wafStatService.getStats().get("xss"));

    }

    @Test
    void disabledWaf() throws ServletException, IOException {
        WAFfilter waFfilter = new WAFfilter(ruleEngineWAF,false,wafAuditService,wafStatService);

        when(ruleEngineWAF.ruleCheck(anyMap(),anyString())).thenReturn(threatType.XSS);

        waFfilter.doFilter(request,response,chain);

        verify(chain).doFilter(request,response);
        verifyNoInteractions(ruleEngineWAF);
        assertEquals(0,wafStatService.getStats().get("xss"));
    }

}
