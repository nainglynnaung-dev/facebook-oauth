package com.ly.facebookauth.service;

import com.ly.facebookauth.model.UserData;
import com.ly.facebookauth.repository.UserDataRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserDataRepository userDataRepository;

    public CustomOAuth2UserService(UserDataRepository userDataRepository) {
        this.userDataRepository = userDataRepository;
    }



    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User=super.loadUser(userRequest);
        String id = oAuth2User.getAttribute("id");
        String name = oAuth2User.getAttribute("name");
        String email = oAuth2User.getAttribute("email");
        String birthday = oAuth2User.getAttribute("birthday");
        String gender = oAuth2User.getAttribute("gender");


        UserData userData=new UserData();
        userData.setId(id);
        userData.setName(name);
        userData.setEmail(email);
        userDataRepository.save(userData);
        return super.loadUser(userRequest);
    }
}
