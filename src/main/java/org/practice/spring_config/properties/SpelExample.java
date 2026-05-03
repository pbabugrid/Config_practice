package org.practice.spring_config.properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SpelExample{
  @Value("#{'${app.names}'.split('-')}")
    private String[] names;
  public  String[] getNames() {
      return names;
  }
}
