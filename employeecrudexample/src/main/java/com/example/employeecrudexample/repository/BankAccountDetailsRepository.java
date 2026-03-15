package com.example.employeecrudexample.repository;

import com.example.employeecrudexample.model.BankAccountDetails;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankAccountDetailsRepository extends MongoRepository<BankAccountDetails,String> {
}
