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
        log.trace("Транзакция удаления: поиск учётной записи");
        Optional<Account> account = accountDAO.findAccountByUsername(dto.getUsername());

        if (account.isEmpty()) {
            log.debug("Удаление не выполнено: учётная запись не найдена");
            return "Удаление не выполнено: учётная запись не найдена";
        }

        accountDAO.deleteAccount(account.get());
        log.trace("Вызов DAO для удаления завершён");
        return "Аккаунт успешно удален";
    }

    public String deleteAccount(Account account) {
        log.trace("Проверяется наличие учётной записи");

        if (accountDAO.findAccountByUsername(account)) {
            log.trace("Учётная запись найдена, вызывается удаление через DAO");
            accountDAO.deleteAccount(account);
            log.trace("Вызов DAO для удаления завершён");
            return "Аккаунт успешно удален";
        } else {
            log.debug("Удаление не выполнено: учётная запись не найдена");
            return "Удаление не выполнено: учётная запись не найдена";
        }
    }
}
