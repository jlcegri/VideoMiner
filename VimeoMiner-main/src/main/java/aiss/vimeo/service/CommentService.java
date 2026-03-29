package aiss.vimeo.service;


import aiss.vimeo.model.Comment.Comment;
import aiss.vimeo.model.Comment.Comments;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommentService {

    @Autowired
    RestTemplate restTemplate;

    public Comment getComment(String videoId, String commentId){
        String uri = "https://api.vimeo.com/videos/"+ videoId+ "/comments/"+ commentId;
        HttpHeaders headers= new HttpHeaders();
        String token= "e775f0d5685ef109090de8dee1b6e93f";
        headers.set("Authorization","bearer "+ token);
        HttpEntity<Comment> request= new HttpEntity<>(null, headers);
        ResponseEntity<Comment> response= restTemplate.exchange(uri, HttpMethod.GET,request, Comment.class);
        return response.getBody();
    }

    public List<Comment> getVideoComments(String videoId, Integer maxComments) {
        List<Comment> res = null;
        if(maxComments==null || maxComments<0){
            System.out.println("El numero maximo de comentarios debe ser mayor o igual a 0");
        }else if(maxComments>0){
            String uri= "https://api.vimeo.com/videos/"+ videoId+"/comments/?per_page="+maxComments;
            HttpHeaders headers= new HttpHeaders();
            String token= "25ea87773a8779c13f997ee68b9fad10";
            headers.set("Authorization","bearer "+ token);
            HttpEntity<Comments> request= new HttpEntity<>(null, headers);
            ResponseEntity<Comments> response= restTemplate.exchange(uri, HttpMethod.GET,request, Comments.class);
            res =  response.getBody().getData();
        }else{
            res = new ArrayList<Comment>();
        }
        return res;
    }

}
