package aiss.vimeo.service;

import aiss.vimeo.model.Channel;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ChannelService {

    @Autowired
    RestTemplate restTemplate;

    public Channel getChannel(String channelId){
        String uri = "https://api.vimeo.com/channels/"+ channelId;
        HttpHeaders headers= new HttpHeaders();
        String token= "e775f0d5685ef109090de8dee1b6e93f";
        headers.set("Authorization","bearer "+ token);
        HttpEntity<Channel> request= new HttpEntity<>(null, headers);
        ResponseEntity<Channel> response= restTemplate.exchange(uri, HttpMethod.GET,request, Channel.class);
        return response.getBody();
    }
}
