package com.pm.miniwaf.Tests;

import com.pm.miniwaf.Filters.RuleEngineWAF;
import com.pm.miniwaf.Filters.threatType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class WafRuleEngineTest {

    private RuleEngineWAF ruleEngineWAF;

    @BeforeEach
    void setUp(){
        ruleEngineWAF = new RuleEngineWAF();
    }

    @Test
    void shouldAllowNormalInput() {

        Map<String, String[]> parameters = Map.of(
                "name", new String[]{"Kunal"}
        );

        assertEquals(
                threatType.NONE,
                ruleEngineWAF.ruleCheck(parameters, "/demo")
        );
    }

    @Test
    void emptyMap(){

        Map<String, String[]> parameters = Map.of();

        assertEquals(threatType.NONE, ruleEngineWAF.ruleCheck(parameters,"/demo"));
    }

    @Test
    void multipleLegitParameters(){
        Map<String, String[]> parameters = Map.of("name",new String[]{"Kunal"},
                                                "usn", new String[]{"1mj24cs076"});

        assertEquals(threatType.NONE, ruleEngineWAF.ruleCheck(parameters,"/demo"));
    }

    @Test
    void multipleValueForOneParameter(){
        Map<String, String[]> parameters = Map.of("name",new String[]{"Kunal,Suchi,Pranav,Raman"});
        assertEquals(threatType.NONE, ruleEngineWAF.ruleCheck(parameters,"/demo"));
    }

    @Test
    void detectXSS() {
        Map<String, String[]> params = Map.of(
                "name", new String[]{"<script>alert(0)</script>"}
        );

        assertEquals(threatType.XSS,
                ruleEngineWAF.ruleCheck(params, "/demo"));
    }

    @Test
    void detectSQLI() {
        Map<String, String[]> params = Map.of(
                "username", new String[]{"' OR 1 = 1"}
        );

        assertEquals(threatType.SQLI,
                ruleEngineWAF.ruleCheck(params, "/demo/sql"));
    }

    @Test
    void detectPathTraversal() {
        Map<String, String[]> params = Map.of(
                "name", new String[]{"../confidential/passwords.txt"}
        );

        assertEquals(threatType.PATH_TRAVERSAL,
                ruleEngineWAF.ruleCheck(params, "/demo/file"));
    }

    @Test
    void allowApostrophe() {
        Map<String, String[]> params = Map.of(
                "username", new String[]{"kunal's"}
        );

        assertEquals(threatType.NONE,
                ruleEngineWAF.ruleCheck(params, "/demo/sql"));
    }

    @Test
    void allowPunctuation() {
        Map<String, String[]> params = Map.of(
                "name", new String[]{"Hello, world!"}
        );

        assertEquals(threatType.NONE,
                ruleEngineWAF.ruleCheck(params, "/demo"));
    }
}
