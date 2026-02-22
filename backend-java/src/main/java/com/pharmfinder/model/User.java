package com.pharmfinder.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data; // to make the code shorter and cleaner.
import lombok.NoArgsConstructor;

import java.util.Date;

@Data 
@NoArgsConstructor
@AllArgsConstructor // mekas the class much shorter, we don't have to write : getters, setters, constructors, to our class ...
public class User {
    private String id;
    private String email;
    private String name;
    private String phone;
    private String pharmacyName;  // Name of pharmacy they manage

    @JsonIgnore  // Never send password hash to client
    private String passwordHash;

    private Date createdAt;
    private Date updatedAt;
}
