package com.klef.soa.sdp.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.MediaType;
import org.springframework.security.web.authentication.ott.GenerateOneTimeTokenFilter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.klef.soa.sdp.UserServiceApplication;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest(classes = UserServiceApplication.class)
@AutoConfigureMockMvc
public class UserServiceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DiscoveryClient discoveryClient;


    // =========================================================
    // COMMON METHOD
    // LOGIN AND GET JWT TOKEN
    // =========================================================

    private String getJWTToken() throws Exception {

        String email = "admin@gmail.com";
        String password = "admin";


        String loginRequest =
                "{"
                + "\"email\":\"" + email + "\","
                + "\"password\":\"" + password + "\""
                + "}";


        MvcResult result =
                mockMvc.perform(
                        post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(loginRequest)
                )
                .andExpect(status().isOk())
                .andReturn();


        String response =
                result.getResponse()
                        .getContentAsString();


        JsonNode jsonNode =
                objectMapper.readTree(response);


        JsonNode tokenNode =
                jsonNode.get("token");


        assertNotNull(
                tokenNode,
                "JWT token was not generated"
        );


        String token =
                tokenNode.asText();


        assertFalse(
                token.isBlank(),
                "JWT token is empty"
        );


        return token;
    }


    // =========================================================
    // TEST CASE 1
    // VALID WORKFLOW
    //
    // Login → JWT → Protected API → Success
    // =========================================================

    @Test
    void testValidWorkflow() throws Exception {

        System.out.println();
        System.out.println("==========================================");
        System.out.println("TEST CASE 1 : VALID WORKFLOW");
        System.out.println("==========================================");


        // -----------------------------------------------------
        // STEP 1 : LOGIN
        // -----------------------------------------------------

        String token =
                getJWTToken();


        System.out.println(
                "JWT generated successfully"
        );

        System.out.println(
                "Token : " + token
        );


        // -----------------------------------------------------
        // STEP 2 : USE JWT
        // -----------------------------------------------------

        MvcResult result =
                mockMvc.perform(
                        get("/users/displayall")
                                .header(
                                        "Authorization",
                                        "Bearer " + token
                                )
                )
                .andExpect(status().isOk())
                .andReturn();


        // -----------------------------------------------------
        // STEP 3 : VERIFY RESPONSE
        // -----------------------------------------------------

        String response =
                result.getResponse()
                        .getContentAsString();


        System.out.println();
        System.out.println(
                "Protected API : /users/displayall"
        );

        System.out.println(
                "Status Code : "
                + result.getResponse().getStatus()
        );

        System.out.println(
                "Response : "
                + response
        );


        assertNotNull(response);

        assertFalse(
                response.isBlank()
        );


        System.out.println();
        System.out.println(
                "TC-1 PASSED"
        );

        System.out.println(
                "Valid credentials → JWT → Protected API → Success"
        );
    }
 // =========================================================
    // TEST CASE 2
    // INVALID JWT
    //
    // Call protected API with invalid token
    // Expected : 401 Unauthorized
    // =========================================================

    @Test
    void testInvalidJWT() throws Exception {

        System.out.println();
        System.out.println("==========================================");
        System.out.println("TEST CASE 2 : INVALID JWT");
        System.out.println("==========================================");


        String invalidToken =
                "invalid-jwt-token";


        MvcResult result =
                mockMvc.perform(
                        get("/users/displayall")
                                .header(
                                        "Authorization",
                                        "Bearer " + invalidToken
                                )
                )
                .andReturn();


        int status =
                result.getResponse()
                        .getStatus();


        String response =
                result.getResponse()
                        .getContentAsString();


        System.out.println(
                "Status Code : " + status
        );

        System.out.println(
                "Response : " + response
        );


        assertEquals(
                401,
                status
        );


        System.out.println();
        System.out.println(
                "TC-2 PASSED : INVALID JWT → 401"
        );
    }

    // =========================================================
    // TEST CASE 3
    // NO JWT TOKEN
    //
    // Call protected API without Authorization header
    //
    // Your current JwtFilter returns 401
    // =========================================================

    @Test
    void testNoJWTToken() throws Exception {

        System.out.println();
        System.out.println("==========================================");
        System.out.println("TEST CASE 3 : NO JWT TOKEN");
        System.out.println("==========================================");


        MvcResult result =
                mockMvc.perform(
                        get("/users/displayall")
                )
                .andReturn();


        int status =
                result.getResponse()
                        .getStatus();


        String response =
                result.getResponse()
                        .getContentAsString();


        System.out.println(
                "Status Code : " + status
        );

        System.out.println(
                "Response : " + response
        );


        assertEquals(
                401,
                status
        );


        System.out.println();
        System.out.println(
                "TC-3 PASSED : NO JWT → 401"
        );
    }


}