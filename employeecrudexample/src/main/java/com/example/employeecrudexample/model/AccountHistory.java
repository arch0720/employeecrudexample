package com.example.employeecrudexample.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "accountHistory")
public class AccountHistory {
    @Id
    private String id;
    private String phoneNumber;
    private String creditBalance;
    private String debitBalance;
    private String totalAmount;
}
