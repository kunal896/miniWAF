package com.pm.miniwaf.Filters;


import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.regex.Pattern;


@Service
public class RuleEngineWAF {

    private static final Pattern XSS_pattern = Pattern.compile("<\\s*script\\s*>", Pattern.CASE_INSENSITIVE);
    private static final Pattern SQLI_Pattern = Pattern.compile("\\s*'\\s+or\\s+1\\s*=\\s*1\\s*", Pattern.CASE_INSENSITIVE);
    private static final Pattern PT_Pattern = Pattern.compile("\\.\\.");

    public threatType ruleCheck(Map<String,String[]> parameterMap, String RequestUri ){
       for(String str[]: parameterMap.values()){
           for(String s: str){

               if(XSS_pattern.matcher(s).find()){

                   return threatType.XSS;
               }

               if(SQLI_Pattern.matcher(s).find()){
                   return threatType.SQLI;
               }

               if(PT_Pattern.matcher(s).find()){
                   return threatType.PATH_TRAVERSAL;
               }
           }
       }
       return threatType.NONE;
    }


}



//        if(parameterMap.values().stream().filter(Objects::nonNull).flatMap(Arrays::stream).anyMatch(s -> s.equalsIgnoreCase("blocked")))
//        {
//            response.sendError(403,"bad boy");
//        }
// above code is using java streams

