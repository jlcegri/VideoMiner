package aiss.vimeo.service;

import aiss.vimeo.model.Caption.Caption;
import aiss.vimeo.model.Caption.Captions;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class CaptionService {

    @Autowired
    RestTemplate restTemplate;

    public Caption getCaption(String videoId, String captionId){
        String uri = "https://api.vimeo.com/videos/"+ videoId+"/texttracks/"+ captionId;
        HttpHeaders headers= new HttpHeaders();
        String token= "e775f0d5685ef109090de8dee1b6e93f";
        headers.set("Authorization","bearer "+ token);
        HttpEntity<Caption> request= new HttpEntity<>(null, headers);
        ResponseEntity<Caption> response= restTemplate.exchange(uri, HttpMethod.GET,request, Caption.class);
        return response.getBody();
    }

    public List<Caption> getVideoCaptions(String videoId){
        String uri= "https://api.vimeo.com/videos/"+ videoId+"/texttracks";
        HttpHeaders headers = new HttpHeaders();
        String token= "25ea87773a8779c13f997ee68b9fad10";
        headers.set("Authorization","bearer "+ token);
        HttpEntity<Captions> request= new HttpEntity<>(null,headers);
        ResponseEntity<Captions> response= restTemplate.exchange(uri, HttpMethod.GET,request, Captions.class);
        return response.getBody().getData();
    }

}
