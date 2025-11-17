package com.minibayeightyeight.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayeightyeight.domain.Account;
import com.minibayeightyeight.dto.AccountDTO;
import com.minibayeightyeight.dto.AccountSearchDTO;
import com.minibayeightyeight.dto.AccountPageDTO;
import com.minibayeightyeight.dto.AccountConvertCriteriaDTO;
import com.minibayeightyeight.service.GenericService;
import com.minibayeightyeight.dto.common.RequestDTO;
import com.minibayeightyeight.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AccountService extends GenericService<Account, Integer> {

	List<Account> findAll();

	ResultDTO addAccount(AccountDTO accountDTO, RequestDTO requestDTO);

	ResultDTO updateAccount(AccountDTO accountDTO, RequestDTO requestDTO);

    Page<Account> getAllAccounts(Pageable pageable);

    Page<Account> getAllAccounts(Specification<Account> spec, Pageable pageable);

	ResponseEntity<AccountPageDTO> getAccounts(AccountSearchDTO accountSearchDTO);
	
	List<AccountDTO> convertAccountsToAccountDTOs(List<Account> accounts, AccountConvertCriteriaDTO convertCriteria);

	AccountDTO getAccountDTOById(Integer accountId);



	
}
