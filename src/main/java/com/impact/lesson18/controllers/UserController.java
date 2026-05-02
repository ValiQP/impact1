package com.impact.lesson18.controllers;


import com.impact.lesson18.DTO.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


import com.impact.lesson18.services.UserService;


@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/create")
    public void createUser(@RequestBody CreateUserRequest request){
        userService.createUser(request);
    }
    @GetMapping("/get_all")
    public List<UserResponse> getAllUsers(){
        return userService.getAllUsers();
    }

    @PostMapping("/email/set")
    public void setEmail(@RequestBody SetEmailRequest email){
        userService.setEmailUser(email);
    }
    @PutMapping("update/{id}")
    public void UpdateUser(@RequestBody UpdateUserPersonalData data,
                           @PathVariable Long id)
    {
        userService.setPersonalData(id, data);
    }
    @PatchMapping("update/birthDate/{id}")
    public void UpdateBirthday(@PathVariable Long id, @RequestBody UpdateBirthDateRequest birthDate){

        userService.setBirthDate(id, birthDate);

    }
    @GetMapping("/get_by_id")
    public UserResponse GetUserByID(@RequestParam Long Id){
        return userService.getUserById(Id);
    }


//    @GetMapping("/users/all")
//    public List<User> getUsers(){
//        return userService.getAllUsers();
//    }
//    @PostMapping("/users/new")
//    public User createUser(@RequestBody User user){
//        return userService.CreateUser(user);
//    }
//    @GetMapping("/users/{id}")
//    public Optional<User> getUserByID(@PathVariable Long id){
//
//        return userService.findByID(id);
//    }
//    @PutMapping("/users/{id}")
//    public Optional<User> putUserData(@PathVariable Long id, @RequestBody User user){
//
//        return userService.putUser(id, user);
//    }
//    @PatchMapping("/users/{id}/password")
//    public Optional<User> patchPassword(@PathVariable Long id, @RequestBody PasswordRequest password){
//       return userService.patchUserPassword(id, password.getPassword());
//    }
//
//    @DeleteMapping("/users/{id}")
//    public ResponseEntity<Boolean> deleteUser(@PathVariable Long id){
//        return userService.disableUser(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }

}
