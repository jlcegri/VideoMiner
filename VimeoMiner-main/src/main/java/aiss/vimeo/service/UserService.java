package aiss.vimeo.service;


import aiss.vimeo.model.User.User;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    @Autowired
    RestTemplate restTemplate;

    public User getUser(String userId){
        String uri = "https://api.vimeo.com/users/"+ userId;
        HttpHeaders headers= new HttpHeaders();
        String token= "e775f0d5685ef109090de8dee1b6e93f";
        headers.set("Authorization","bearer "+ token);
        HttpEntity<User> request= new HttpEntity<>(null, headers);
        ResponseEntity<User> response= restTemplate.exchange(uri, HttpMethod.GET,request, User.class);
        return response.getBody();
    }

}
