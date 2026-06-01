package org.practice.spring_config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import javax.swing.text.AbstractDocument;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
public class hometest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testApi() throws Exception {
        mockMvc.perform(get("/dates")).andExpect(content().string("HH:mm:ssss"));
    }

}
