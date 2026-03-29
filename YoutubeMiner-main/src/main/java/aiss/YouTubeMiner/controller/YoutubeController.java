package aiss.YouTubeMiner.controller;

import aiss.YouTubeMiner.model.youtube.caption.Caption;
import aiss.YouTubeMiner.model.youtube.channel.Channel;
import aiss.YouTubeMiner.model.youtube.comment.Comment;
import aiss.YouTubeMiner.model.youtube.videoSnippet.VideoSnippet;
import aiss.YouTubeMiner.services.CaptionService;
import aiss.YouTubeMiner.services.ChannelService;
import aiss.YouTubeMiner.services.CommentService;
import aiss.YouTubeMiner.services.VideoService;

import aiss.YouTubeMiner.transformations.CaptionTransform;
import aiss.YouTubeMiner.transformations.ChannelTransform;
import aiss.YouTubeMiner.transformations.CommentTransform;
import aiss.YouTubeMiner.transformations.VideoTransform;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import aiss.YouTubeMiner.model.videoMiner.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Tag(name = "Channel", description = "Channel management API")
@RestController
@RequestMapping("/api/youtube/v3/channels")
public class YoutubeController {

    @Autowired
    ChannelService channelService;
    @Autowired
    VideoService videoService;
    @Autowired
    CommentService commentService;
    @Autowired
    CaptionService captionService;
    @Autowired
    RestTemplate restTemplate;

    @Operation(
            summary = "Retrieve a channel",
            description = "Get a YouTube channel associated to id",
            tags = { "channel", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Channel.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/{id}")
    public ChannelVideo findChannel(@Parameter(description = "id of the channel to be found") @PathVariable String id,
                                    @Parameter(description = "parameter to limit the number of videos") @RequestParam(required = false, defaultValue = "10") Integer sizeVideo,
                                    @Parameter(description = "parameter to limit the number of comments") @RequestParam(required = false, defaultValue = "10") Integer sizeComment
    ) {
        Channel channelYoutube = channelService.findChannel(id);
        ChannelVideo channel = ChannelTransform.channelTransform(channelYoutube);

        Integer maxVideo = sizeVideo == null ? 10 : sizeVideo;
        Integer maxComment = sizeComment == null ? 10 : sizeComment;

        List<VideoSnippet> videosYoutube = videoService.findVideos(id,maxVideo);
        List<VideoVideo> videos = new LinkedList<>();

        for(VideoSnippet videoYoutube:videosYoutube){
            VideoVideo video= VideoTransform.videoTransform(videoYoutube);
            List<CommentVideo> comments = commentService.findComments(videoYoutube.getSnippet().getResourceId().getVideoId(), maxComment ).stream().map(CommentTransform::commentTransform).toList();
            video.setComments(comments);
            List<CaptionVideo> captions= captionService.findCaptions(videoYoutube.getSnippet().getResourceId().getVideoId()).stream().map(CaptionTransform::captionTransform).toList();
            video.setCaptions(captions);
            videos.add(video);
        }
        channel.setVideos(videos);
        return channel;
    }

    @Operation(
            summary = "Insert a channel",
            description = "Insert a YouTube channel associated to id into VideoMiner",
            tags = { "channel", "post" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Channel.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PostMapping("/{id}")
    public ChannelVideo postChannel(@Parameter(description = "id of the channel to be found") @PathVariable String id,
                                    @Parameter(description = "parameter to limit the number of videos") @RequestParam(required = false, defaultValue = "10") Integer sizeVideo,
                                    @Parameter(description = "parameter to limit the number of comments") @RequestParam(required = false, defaultValue = "10") Integer sizeComment
    ){
        Integer maxVideo = sizeVideo == null ? 10 : sizeVideo;
        Integer maxComment = sizeComment == null ? 10 : sizeComment;
        ChannelVideo channel = findChannel(id, maxVideo, maxComment);

        String uri = "http://localhost:8080/videominer/channels";

        HttpHeaders headers = new HttpHeaders();
        HttpEntity<ChannelVideo> request = new HttpEntity<>(channel, headers);
        ResponseEntity<ChannelVideo> response = restTemplate.exchange(uri, HttpMethod.POST, request, ChannelVideo.class);
        return response.getBody();
    }
    }

