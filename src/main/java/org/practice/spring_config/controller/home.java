package org.practice.spring_config.controller;

import org.practice.spring_config.properties.AppProperties;
import org.practice.spring_config.properties.SpelExample;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class home {
    @Autowired
    private AppProperties appProperties;
    @Autowired
    private SpelExample spelExample;

    @GetMapping("/dates")
    public String getdateformat() {
        return appProperties.getTimeFormat()+" "+appProperties.getDateFormat();
    }
    @GetMapping("/names")
    public String[] getnames() {
        return spelExample.getNames();
    }
}
