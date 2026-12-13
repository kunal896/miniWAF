package com.pm.miniwaf.Tests;


import com.pm.miniwaf.Filters.threatType;
import com.pm.miniwaf.Services.WafStatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class WafStatServiceTest {


    private WafStatService wafStatService;

    @BeforeEach
    void setUp(){
        wafStatService = new WafStatService();
    }

    @Test
    public void shouldRecordAllowedRequest(){

        wafStatService.recordAllowed();

        assertEquals(1L,wafStatService.getStats().get("allowed"));
    }

    @Test
    public void countersZero(){

        assertEquals(0,wafStatService.getStats().get("xss"));
        assertEquals(0,wafStatService.getStats().get("sqli"));
        assertEquals(0,wafStatService.getStats().get("pt"));
        assertEquals(0,wafStatService.getStats().get("allowed"));
    }

    @Test
    public void incrementAccordingToThreat(){

        wafStatService.recordBlocked(threatType.XSS);
        assertEquals(1L,wafStatService.getStats().get("xss"));
        wafStatService.recordBlocked(threatType.PATH_TRAVERSAL);
        assertEquals(1L,wafStatService.getStats().get("pt"));
        wafStatService.recordBlocked(threatType.SQLI);
        assertEquals(1L,wafStatService.getStats().get("sqli"));

    }

    @Test
    public void CombinedTotal(){

        wafStatService.recordBlocked(threatType.XSS);
        wafStatService.recordBlocked(threatType.PATH_TRAVERSAL);
        wafStatService.recordBlocked(threatType.SQLI);
        wafStatService.recordAllowed();

        assertEquals(4L,wafStatService.getStats().get("totalInspected"));
    }

    @Test
    public void incrementOneOnly(){

        wafStatService.recordBlocked(threatType.XSS);

        assertEquals(0,wafStatService.getStats().get("sqli"));
        assertEquals(0,wafStatService.getStats().get("pt"));
        assertEquals(0,wafStatService.getStats().get("allowed"));

        assertEquals(1L,wafStatService.getStats().get("xss"));
    }

}
