package com.pm.miniwaf.Controllers;


import com.pm.miniwaf.Services.WafStatService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class WafStatController {

    WafStatService wafStatService;
    public WafStatController(WafStatService wafStatService) {
        this.wafStatService = wafStatService;
    }

    @GetMapping("/api/waf/stats")
    public Map<String,Long> getWafStats(){
        return wafStatService.getStats();
    }

}
