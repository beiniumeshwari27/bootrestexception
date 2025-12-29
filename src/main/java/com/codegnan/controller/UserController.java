package com.codegnan.controller;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.codegnan.dto.UserDto;
import com.codegnan.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/users")
public class UserController {
   private static final Logger log =
           LoggerFactory.getLogger(UserController.class);
   private final UserService userService;
   public UserController(UserService userService) {
       this.userService = userService;
   }
   /* ============================
      CREATE USER
      ============================ */
   @PostMapping
   @ResponseStatus(HttpStatus.CREATED)
   @Operation(summary = "Create a new user")
   public UserDto createUser(@Valid @RequestBody UserDto userDto) {
       log.info("Creating user with email: {}", userDto.getEmailAddress());
       return userService.saveUser(userDto);
   }
   /* ============================
      GET USER BY ID
      ============================ */
   @GetMapping("/{userId}")
   @ResponseStatus(HttpStatus.OK)
   @Operation(summary = "Get user by ID")
   public UserDto getUser(@PathVariable Integer userId) {
       log.info("Fetching user with id: {}", userId);
       return userService.findByUserId(userId);
   }
   /* ============================
      GET ALL USERS
      ============================ */
   @GetMapping
   @ResponseStatus(HttpStatus.OK)
   @Operation(summary = "Get all users")
   public List<UserDto> getAllUsers() {
       log.info("Fetching all users");
       return userService.findAllUsers();
   }
   /* ============================
      UPDATE USER
      ============================ */
   @PutMapping("/{userId}")
   @ResponseStatus(HttpStatus.OK)
   @Operation(summary = "Update user by ID")
   public UserDto updateUser(
           @PathVariable Integer userId,
           @Valid @RequestBody UserDto userDto) {
       log.info("Updating user with id: {}", userId);
       return userService.updateUser(userId, userDto);
   }
   /* ============================
      DELETE USER
      ============================ */
   @DeleteMapping("/{userId}")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   @Operation(summary = "Delete user by ID")
   public void deleteUser(@PathVariable Integer userId) {
       log.info("Deleting user with id: {}", userId);
       userService.deleteByUserId(userId);
   }
   /* ============================
      BULK CREATE USERS
      ============================ */
   @PostMapping("/bulk")
   @ResponseStatus(HttpStatus.CREATED)
   @Operation(summary = "Create multiple users")
   public List<UserDto> createUsers(
           @RequestBody List<@Valid UserDto> userDtos) {
       log.info("Creating {} users in bulk", userDtos.size());
       return userService.saveAllUsers(userDtos);
   }
}