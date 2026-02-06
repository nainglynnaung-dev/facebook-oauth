package com.ly.facebookauth.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/")
public class HelloController {

    @GetMapping
    public Map<String,Object> aut(OAuth2AuthenticationToken oAuth2AuthenticationToken){
        assert oAuth2AuthenticationToken.getPrincipal() != null;
        return oAuth2AuthenticationToken.getPrincipal().getAttributes();

    }
}
