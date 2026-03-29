package aiss.videominer.controller;

import aiss.videominer.exception.UserException;
import aiss.videominer.model.User;
import aiss.videominer.repository.UserRepository;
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

@Tag(name = "User", description = "User management API")
@RestController
@RequestMapping("/videominer/users")
public class UserController {

    @Autowired
    UserRepository repository;

    @Operation(
            summary = "Retrieve all users",
            description = "Get a list of users",
            tags = { "user", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = User.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping
    public List<User> findAll(){
        return repository.findAll();
    }

    @Operation(
            summary = "Retrieve a user",
            description = "Get a user associated to id",
            tags = { "user", "get" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = User.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/{id}")
    public User findOne(@Parameter(description = "id of the user to be found") @PathVariable Long id) throws UserException {
        Optional<User> optionalUser = repository.findById(id);
        if(optionalUser.isEmpty()){
            throw new UserException();
        }
        return optionalUser.get();
    }

    @Operation(
            summary = "Insert a user",
            description = "Insert a user",
            tags = { "user", "post" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = User.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PostMapping
    public User create(@Parameter(description = "user to be posted") @Valid @RequestBody User user){
        return repository.save(user);
    }

    @Operation(
            summary = "Update a user",
            description = "Update a user associated to id",
            tags = { "user", "put" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = User.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @PutMapping("/{id}")
    public void update(@Parameter(description = "updated user") @Valid @RequestBody User updUser, @Parameter(description = "id of the user to be updated") @PathVariable long id)
            throws UserException{
        Optional<User> opUser = repository.findById(id);
        if(opUser.isEmpty()){
            throw new UserException();
        }
        User user = opUser.get();
        user.setName(updUser.getName());
        user.setUser_link(updUser.getUser_link());
        user.setPicture_link(updUser.getPicture_link());
        repository.save(user);
    }

    @Operation(
            summary = "Delete a user",
            description = "Delete a user associated to id",
            tags = { "user", "destroy" })
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = User.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
    })
    @DeleteMapping("/{id}")
    public void delete(@Parameter(description = "id of the user to be deleted") @PathVariable long id){
        if(repository.existsById(id)){
            repository.deleteById(id);
        }
    }
}
