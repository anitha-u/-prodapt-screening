package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Skeleton template for a controller test using MockMvc.
 *
 * You can use annotations from JUnit 5 such as @ParameterizedTest, @ValueSauce,
 * @CsvSource and @MethodSource for your test data.
 *
 * Example usage of mockMvc for a GET request
 * mockMvc.perform(get("/path-to-your-endpoint").param("your-query-param", param-value))
 *                 .andExpect(status().whateverStatusCodeYouExpect())
 *                 .andExpect(content().string("string-you-expect-in-response")).
 *                 .andExpect(jsonPath("$.jsonField").value("json-value-you-expect"));
 */
@SpringBootTest
@AutoConfigureMockMvc
class DemoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    // add your test cases here
    @Test
    void testRemoveFirstAndLastCharacter_eloquent() throws Exception {
        mockMvc.perform(get("/remove").param("originalString", "eloquent")).andExpect(status().isOk())
                .andExpect(content().string("loquen"));
    }

    @Test
    void testRemoveFirstAndLastCharacter_country() throws Exception {
        mockMvc.perform(get("/remove").param("originalString", "country")).andExpect(status().isOk())
                .andExpect(content().string("ountr"));
    }

    @Test
    void testRemoveFirstAndLastCharacter_person()  throws Exception {
        mockMvc.perform(get("/remove").param("originalString", "person")).andExpect(status().isOk())
                .andExpect(content().string("erso"));
    }
    @Test
    void testRemoveFirstAndLastCharacter_xyz() throws Exception {
        mockMvc.perform(get("/remove").param("originalString", "xyz")).andExpect(status().isOk())
                .andExpect(content().string("y"));
    }
     @Test
    void testRemoveFirstAndLastCharacter_twoCharacters() throws Exception {
        mockMvc.perform(get("/remove").param("originalString", "ab")).andExpect(status().isOk())
                .andExpect(content().string(""));
     }

     @Test
    void  testRemoveFirstAndLastCharacter_oneCharacter() throws Exception {
        mockMvc.perform(get("/remove").param("originalString", "a"))
                .andExpect(status().isBadRequest() ).andExpect(content().string("String length must be 2 character"));

     }

     @Test
    void testRemoveFirstAndLastCharacter_emptyString()  throws Exception {
         mockMvc.perform(get("/remove").param("originalString", ""))
                 .andExpect(status().isBadRequest() ).andExpect(content().string("String length must be 2 character"));
     }

     @Test
    void testRemoveFirstAndLastCharacter_noParameter() throws Exception {
         mockMvc.perform(get("/remove"))
                 .andExpect(status().isBadRequest());
     }
     @Test
    void testRemoveFirstAndLastCharacter_numbersAndSpecialChars()  throws Exception {
        mockMvc.perform(get("/remove").param("originalString", "123%qwerty+"))
                .andExpect(status().isOk())
                .andExpect(content().string("23%qwerty"));
     }

     @Test
    void testRemoveFirstAndLastCharacter_withSpaces()   throws Exception {
        mockMvc.perform(get("/remove").param("originalString", " testing program "))
                .andExpect(status().isOk())
                .andExpect(content().string("testing program"));
     }

     @Test
    void testRemoveFirstAndLastCharacter_onlySpecialChars() throws Exception{
        mockMvc.perform(get("/remove").param("originalString", "!@#$%^"))
                .andExpect(status().isOk())
                .andExpect(content().string("@#$%"));
     }
}
