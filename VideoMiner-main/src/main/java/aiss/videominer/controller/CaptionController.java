package aiss.videominer.controller;



import aiss.videominer.exception.CaptionException;
import aiss.videominer.model.Caption;
import aiss.videominer.repository.CaptionRepository;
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

@Tag(name = "Caption", description = "Caption management API")
@RestController
@RequestMapping("/videominer/captions")
public class CaptionController {

    @Autowired
    CaptionRepository captionRepository;

    @Operation(
            summary = "Retrieve all captions",
            description = "Get a list of captions",
            tags = { "caption", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Caption.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping
    public List<Caption> findAll(){
        return captionRepository.findAll();
    }

    @Operation(
            summary = "Retrieve a caption",
            description = "Get a caption associated to id",
            tags = { "caption", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Caption.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/{id}")
    public Caption findOne(@Parameter(description = "id of the caption to be found") @PathVariable String id) throws CaptionException {
        Optional<Caption> caption = captionRepository.findById(id);
        if(caption.isEmpty()){
            throw new CaptionException();
        }
        return caption.get();
    }

    @Operation(
            summary = "Insert a caption",
            description = "Insert a caption",
            tags = { "caption", "post" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Caption.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PostMapping
    public Caption create(@Parameter(description = "caption to be posted") @Valid @RequestBody Caption caption){
        return captionRepository.save(caption);
    }

    @Operation(
            summary = "Update a caption",
            description = "Update a caption associated to id",
            tags = { "caption", "put" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Caption.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PutMapping("/{id}")
    public void update(@Parameter(description = "updated caption") @Valid @RequestBody Caption updCaption, @Parameter(description = "id of the caption to be updated") @PathVariable String id)
            throws CaptionException{
        Optional<Caption> opCaption = captionRepository.findById(id);

        if(opCaption.isEmpty()){
            throw new CaptionException();
        }
        Caption caption = opCaption.get();
        caption.setName(updCaption.getName());
        caption.setLanguage(updCaption.getLanguage());
        captionRepository.save(caption);
    }

    @Operation(
            summary = "Delete a caption",
            description = "Delete a caption associated to id",
            tags = { "caption", "destroy" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Caption.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @DeleteMapping("/{id}")
    public void delete(@Parameter(description = "id of the caption to be deleted") @PathVariable String id){
        if(captionRepository.existsById(id)){
            captionRepository.deleteById(id);
        }
    }
}