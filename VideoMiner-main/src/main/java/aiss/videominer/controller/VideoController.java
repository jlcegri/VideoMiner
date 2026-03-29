package aiss.videominer.controller;

import aiss.videominer.exception.VideoException;
import aiss.videominer.model.Video;
import aiss.videominer.repository.VideoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Video", description = "Video management API")
@RestController
@RequestMapping("/videominer/videos")
public class VideoController {

    @Autowired
    VideoRepository videoRespository;

    @Operation(
            summary = "Retrieve all videos",
            description = "Get a list of videos",
            tags = { "video", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Video.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping
    public List<Video> findAll() {
        return videoRespository.findAll();
    }

    @Operation(
            summary = "Retrieve a video",
            description = "Get a video associated to id",
            tags = { "video", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Video.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/{id}")
    public Video findOne(@Parameter(description = "id of the video to be found") @PathVariable String id) throws VideoException {
        Optional<Video> optionalVideo = videoRespository.findById(id);
        if(optionalVideo.isEmpty()){
            throw new VideoException();
        }
        return optionalVideo.get();
    }

    @Operation(
            summary = "Insert a video",
            description = "Insert a video",
            tags = { "video", "post" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Video.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PostMapping
    public Video create(@Parameter(description = "video to be posted") @Valid @RequestBody Video video){
        return videoRespository.save(video);
    }

    @Operation(
            summary = "Update a video",
            description = "Update a video associated to id",
            tags = { "video", "put" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Video.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PutMapping("/{id}")
    public void update(@Parameter(description = "updated video") @Valid @RequestBody Video video, @Parameter(description = "id of the video to be updated") @PathVariable String id)
            throws VideoException{
        Optional<Video> opVideo = videoRespository.findById(id);
        if(opVideo.isEmpty()){
            throw new VideoException();
        }
        Video videoData = opVideo.get();
        videoData.setName(video.getName());
        videoData.setDescription(video.getDescription());
        videoData.setReleaseTime(video.getReleaseTime());
        videoRespository.save(videoData);
    }

    @Operation(
            summary = "Delete a video",
            description = "Delete a video associated to id",
            tags = { "video", "destroy" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Video.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @DeleteMapping("/{id}")
    public void delete(@Parameter(description = "id of the video to be deleted") @PathVariable String id) {
        if(videoRespository.existsById(id)){
            videoRespository.deleteById(id);
        }
    }
}