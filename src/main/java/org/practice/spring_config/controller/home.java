package org.practice.spring_config.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.practice.spring_config.properties.AppProperties;
import org.practice.spring_config.properties.SpelExample;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class home {
    @Autowired
    private AppProperties appProperties;
    @Autowired
    private SpelExample spelExample;

    @GetMapping("/dates")
    @Operation(description = "Getting the Date from the Properties file")
    public String getdateformat() {
       return appProperties.getTimeFormat();

    }
    @GetMapping("/names")
    @Operation(description = "Getting the names from the properties file")
    public String[] getnames() {
        return spelExample.getNames();
    }

    @Operation(summary = "Testing the GetString method")
    @GetMapping("/string")
    public String getstring() {
        System.out.println("getstring");
        return "from controller";
    }
    @Operation(description = "Accessing the path variables")
    @GetMapping("/{name}")

    public String getname(
            @Parameter(description = "Name to display ")
            @PathVariable("name") String name) {
        return name;
    }
}
