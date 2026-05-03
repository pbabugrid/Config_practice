package org.practice.spring_config.clirunner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.AbstractEnvironment;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class AppStartupRunner implements CommandLineRunner {
    @Autowired
    private Environment environment;
    @Autowired
    private ApplicationContext applicationContext;

    @Override
    public void run(String... args) {
        System.out.println("----ENVIRONMENT PROPERTIES----");
        for (String key:((AbstractEnvironment) environment).getPropertySources().stream()
                .map(ps->ps.getName())
                .toList()){
            System.out.println(key);
        }
        System.out.println("----BEAN NAMES---");
        String [] beanNames = applicationContext.getBeanDefinitionNames();
        Arrays.sort(beanNames);
        for (String beanName:beanNames){
            System.out.println(beanName);
        }

    }
}
