package com.ly.facebookauth.repository;

import com.ly.facebookauth.model.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDataRepository extends JpaRepository<UserData, Long> {
}
