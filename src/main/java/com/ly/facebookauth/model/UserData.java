package com.ly.facebookauth.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "U001")
@Data
public class UserData {

    @Id
    private String id;
    private String email;
    private String name;
}
