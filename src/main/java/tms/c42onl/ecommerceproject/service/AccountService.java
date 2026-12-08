package tms.c42onl.ecommerceproject.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.AccountDAO;
import tms.c42onl.ecommerceproject.dto.AccountDTO;
import tms.c42onl.ecommerceproject.entity.Account;

import java.util.Optional;

@Slf4j
@Service
@Transactional
public class AccountService {

    @Autowired
    private AccountDAO accountDAO;

    public String deleteAccount(AccountDTO dto) {
        log.trace("Проверка права на удаление");
        Optional<Account> account = accountDAO.findAccountByUsername(dto.getUsername());
        if(account.isPresent()) {
            log.trace("Удаление передано в Hibernate");
            accountDAO.deleteAccount(account.get());
            log.trace("Transaction has been done");
            return "Account has been deleted";
        } else {
            log.trace("Account not found");
            return "Account not found";
        }
    }

    public String deleteAccount(Account account) {
        log.trace("Проверка права на удаление");
        if(accountDAO.findAccountByUsername(account)) {
            log.trace("Удаление передано в Hibernate");
            accountDAO.deleteAccount(account);
            log.trace("Transaction has been done");
            return "Account has been deleted";
        } else {
            log.trace("Account not found");
            return "Account not found";
        }
    }
}
