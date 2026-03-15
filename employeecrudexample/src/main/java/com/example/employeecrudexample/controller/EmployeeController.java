package com.example.employeecrudexample.controller;

import com.example.employeecrudexample.model.AccountHistory;
import com.example.employeecrudexample.model.BankAccountDetails;
import com.example.employeecrudexample.model.Employee;
import com.example.employeecrudexample.repository.AccountHistoryRepository;
import com.example.employeecrudexample.repository.BankAccountDetailsRepository;
import com.example.employeecrudexample.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private BankAccountDetailsRepository bankAccountDetailsRepository;
    @Autowired
    private AccountHistoryRepository accountHistoryRepository;


    @PostMapping("/saveEmployee")
    public Employee createEmployee(@RequestBody Employee employee){

        return employeeRepository.save(employee);

    }

    @PostMapping("/creditBalance")
    public BankAccountDetails createBankAccount(@RequestBody BankAccountDetails accountDetails){

        return bankAccountDetailsRepository.save(accountDetails);

    }

    @PostMapping("/saveHistory")
    public AccountHistory createAccountHistory(@RequestBody AccountHistory accountHistory){

        return accountHistoryRepository.save(accountHistory);

    }

}
