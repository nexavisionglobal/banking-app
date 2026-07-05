package com.kodegravity.bankingapp.service;

import com.kodegravity.bankingapp.dto.AccountDto;
import com.kodegravity.bankingapp.entity.Account;

public interface AccountService {
    AccountDto createAccount (AccountDto accountDto);

    AccountDto getAccountById(Long id);

}
