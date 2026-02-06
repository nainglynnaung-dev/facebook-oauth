package com.ly.facebookauth.service.impl;

import com.ly.facebookauth.repository.UserDataRepository;
import com.ly.facebookauth.service.UserDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDataServiceImpl implements UserDataService {

    private final UserDataRepository userDataRepository;
}
