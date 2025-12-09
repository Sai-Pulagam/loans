package com.springboot.loans.service;

import com.springboot.loans.dto.LoansDTO;

public interface LoansService {

    void createLoan(String mobileNumber);

    LoansDTO fetchLoan(String mobileNumber);

    boolean updateLoan(LoansDTO loansDto);

    boolean deleteLoan(String mobileNumber);

}
