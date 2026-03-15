package com.example.employeecrudexample.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection="bankAccountDetails")
public class BankAccountDetails {

    @Id
    private String id;
    private String accountEmail;
    private String phoneNumber;
    private AccountHistory accountHistory;

}
