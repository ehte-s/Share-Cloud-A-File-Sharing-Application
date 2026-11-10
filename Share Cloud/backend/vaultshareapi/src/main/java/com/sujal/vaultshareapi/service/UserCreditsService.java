package com.sujal.vaultshareapi.service;

import com.sujal.vaultshareapi.document.UserCredits;
import com.sujal.vaultshareapi.repository.UserCreditsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserCreditsService {

    private final UserCreditsRepository userCreditsRepository;

    public UserCredits createInitialCredits(String clerkId){
        UserCredits userCredits = UserCredits.builder()
                .clerkId(clerkId)
                .credits(5)
                .plan("BASIC")
                .build();

        userCreditsRepository.save(userCredits);
        return userCredits;
    }
}
