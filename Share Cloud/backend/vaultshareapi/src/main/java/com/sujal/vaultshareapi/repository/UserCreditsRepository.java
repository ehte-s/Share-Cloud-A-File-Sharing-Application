package com.sujal.vaultshareapi.repository;

import com.sujal.vaultshareapi.document.UserCredits;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserCreditsRepository extends MongoRepository<UserCredits,String> {

}
