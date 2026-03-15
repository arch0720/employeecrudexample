package com.example.employeecrudexample.repository;

import com.example.employeecrudexample.model.AccountHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountHistoryRepository extends MongoRepository<AccountHistory,String> {
}
