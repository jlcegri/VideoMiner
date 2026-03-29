package aiss.vimeo.service;


import aiss.vimeo.model.Video.Video;
import aiss.vimeo.model.Video.Videos;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Service
public class VideoService {

    @Autowired
    RestTemplate restTemplate;

    public Video getVideo(String videoId) {
        String uri = "https://api.vimeo.com/videos/" + videoId;
        HttpHeaders headers = new HttpHeaders();
        String token = "e775f0d5685ef109090de8dee1b6e93f";
        headers.set("Authorization", "bearer " + token);
        HttpEntity<Video> request = new HttpEntity<>(null, headers);
        ResponseEntity<Video> response = restTemplate.exchange(uri, HttpMethod.GET, request, Video.class);
        return response.getBody();
    }

    public List<Video> getVideos(String channelId, Integer maxVideos) {
        List<Video> res = null;
        if (maxVideos == null || maxVideos < 0) {
            System.out.println("El numero maximo de videos debe ser mayor o igual a 0");
        } else if (maxVideos > 0) {
            String uri = "https://api.vimeo.com/channels/" + channelId + "/videos" + "?per_page=" + maxVideos;
            HttpHeaders headers = new HttpHeaders();
            String token = "e775f0d5685ef109090de8dee1b6e93f";
            headers.set("Authorization", "bearer " + token);
            HttpEntity<Videos> request = new HttpEntity<>(null, headers);
            ResponseEntity<Videos> response = restTemplate.exchange(uri, HttpMethod.GET, request, Videos.class);
            res =  response.getBody().getData();
        } else {
            res = new ArrayList<Video>();
        }
        return res;
    }
}
