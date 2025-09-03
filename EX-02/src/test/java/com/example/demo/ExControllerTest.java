package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.ex2.Ex2Controller;

@WebMvcTest(Ex2Controller.class) // 실제 컨트롤러 지정
public class ExControllerTest {
    
    @Autowired
    private MockMvc mvc;
    
    @Test 
    public void testList() throws Exception { 
        String result = mvc.perform(get("/rest1"))   // GET 요청 수행
                           .andExpect(status().isOk()) // 200 OK 기대
                           .andReturn()                
                           .getResponse()              
                           .getContentAsString();      // Body → String 변환

        System.out.println(result); // 응답 출력
    }
}
