package aiss.videominer.controller;

import aiss.videominer.exception.CommentException;
import aiss.videominer.model.Comment;
import aiss.videominer.repository.CommentRepository;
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

@Tag(name = "Comment", description = "Comment management API")
@RestController
@RequestMapping("/videominer/comments")
public class CommentController {

    @Autowired
    CommentRepository repository;

    @Operation(
            summary = "Retrieve all comments",
            description = "Get a list of comments",
            tags = { "comment", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Comment.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping
    public List<Comment> findAll(){
        return repository.findAll();
    }

    @Operation(
            summary = "Retrieve a comments",
            description = "Get a comments associated to id",
            tags = { "comment", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Comment.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/{id}")
    public Comment findOne(@Parameter(description = "id of the comment to be found") @PathVariable String id) throws CommentException {
        Optional<Comment> optionalComment = repository.findById(id);
        if (optionalComment.isEmpty()) {
            throw new CommentException();
        }
        return optionalComment.get();
    }

    @Operation(
            summary = "Insert a comment",
            description = "Insert a comment",
            tags = { "comment", "post" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Comment.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PostMapping
    public Comment create(@Parameter(description = "comment to be posted") @Valid @RequestBody Comment comment){
        return repository.save(comment);
    }

    @Operation(
            summary = "Update a comment",
            description = "Update a comment associated to id",
            tags = { "comment", "put" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Comment.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PutMapping("/{id}")
    public void update(@Parameter(description = "updated comment") @Valid @RequestBody Comment comment, @Parameter(description = "id of the comment to be updated") @PathVariable String id)
            throws CommentException{
        Optional<Comment> opComment = repository.findById(id);
        if(opComment.isEmpty()){
            throw new CommentException();
        }
        Comment commentData = opComment.get();
        commentData.setText(comment.getText());
        commentData.setCreatedOn(comment.getCreatedOn());
        commentData.setAuthor(comment.getAuthor());
        repository.save(commentData);
    }

    @Operation(
            summary = "Delete a comment",
            description = "Delete a comment associated to id",
            tags = { "comment", "destroy" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = Comment.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @DeleteMapping("/{id}")
    public void delete(@Parameter(description = "id of the comment to be deleted") @PathVariable String id){
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
    }
}
