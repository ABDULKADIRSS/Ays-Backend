package com.ays.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ays.Dto.DtoUser;
import com.ays.Dto.DtoUserIU;
import com.ays.Services.IUserService;

@RestController
@RequestMapping("/rest/api/ays/user")
public class UserController {

    @Autowired
    private IUserService userService;

     @PostMapping("/create")
    public ResponseEntity<DtoUser> createUser(@RequestBody DtoUserIU dtoUserIU) {
        DtoUser dtoUser = userService.save(dtoUserIU);
        return new ResponseEntity<>(dtoUser, HttpStatus.CREATED);
    }
    
     @GetMapping("/find/{id}")
    public ResponseEntity<DtoUser> getUser(@PathVariable Long id) {
        DtoUser dtoUser = userService.findById(id);
        return ResponseEntity.ok(dtoUser);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<DtoUser> updateUser(@PathVariable Long id, @RequestBody DtoUserIU dtoUserIU) {
    DtoUser updatedUser = userService.updateUser(id, dtoUserIU);
    return ResponseEntity.ok(updatedUser);
}






}
