package aiss.vimeo.controller;

import aiss.vimeo.model.Channel;
import aiss.vimeo.model.Video.Video;
import aiss.vimeo.model.VideoMiner.VideoCaption;
import aiss.vimeo.model.VideoMiner.VideoChannel;
import aiss.vimeo.model.VideoMiner.VideoComment;
import aiss.vimeo.model.VideoMiner.VideoVideo;
import aiss.vimeo.service.CaptionService;
import aiss.vimeo.service.ChannelService;
import aiss.vimeo.service.CommentService;
import aiss.vimeo.service.VideoService;
import aiss.vimeo.transformations.CaptionTransform;
import aiss.vimeo.transformations.ChannelTransform;
import aiss.vimeo.transformations.CommentTransfrom;
import aiss.vimeo.transformations.VideoTransform;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
@Tag(name = "Channel", description = "Channel management API")
@RestController
@RequestMapping("/api/channel")
public class VimeoController {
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
            description = "Get a Vimeo channel associated to id",
            tags = { "channel", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Channel.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/{id}")
    public VideoChannel findChannel(@Parameter(description = "id of the channel to be found") @PathVariable String id,
                                    @Parameter(description = "parameter to limit the number of videos") @RequestParam(required = false,defaultValue = "10") int maxVideos,
                                    @Parameter(description = "parameter to limit the number of comments") @RequestParam(required = false,defaultValue = "10") int maxComments ){
        Channel channelVimeo = channelService.getChannel(id);
        VideoChannel channel = ChannelTransform.channelTransform(channelVimeo);
        List<VideoVideo> videos = new ArrayList<>();
        List<Video> videosVimeo = videoService.getVideos(channelVimeo.getId(), maxVideos);
        for (Video videoVimeo : videosVimeo) {
           VideoVideo video = VideoTransform.videoTransform(videoVimeo);
            List<VideoComment> comments = commentService.getVideoComments(videoVimeo.getId(), maxComments).stream().map(CommentTransfrom::commentTransform).toList();
            video.setComments(comments);
            List<VideoCaption> captions = captionService.getVideoCaptions(videoVimeo.getId()).stream().map(CaptionTransform::captionTransform).toList();
            video.setCaptions(captions);
            videos.add(video);
        }
        channel.setVideos(videos);
        return channel;
    }

    @Operation(
            summary = "Insert a channel",
            description = "Insert a Vimeo channel associated to id into VideoMiner",
            tags = { "channel", "post" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Channel.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PostMapping("/{id}")
    public VideoChannel postChannel(@Parameter(description = "id of the channel to be found") @PathVariable String id,
                                    @Parameter(description = "parameter to limit the number of videos") @RequestParam(required = false,defaultValue = "10") int maxVideos,
                                    @Parameter(description = "parameter to limit the number of comments") @RequestParam(required = false,defaultValue = "10") int maxComments ) {

        VideoChannel channel = findChannel(id,maxVideos,maxComments);
        String uri= "http://localhost:8080/videominer/channels";
        HttpHeaders headers= new HttpHeaders();
        HttpEntity<VideoChannel> request= new HttpEntity<>(channel, headers);
        ResponseEntity<VideoChannel> response= restTemplate.exchange(uri, HttpMethod.POST,request, VideoChannel.class);
        return response.getBody();
    }
}
