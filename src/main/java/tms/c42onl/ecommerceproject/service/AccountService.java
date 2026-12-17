package tms.c42onl.ecommerceproject.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.AccountDAO;
import tms.c42onl.ecommerceproject.dto.AccountDTO;
import tms.c42onl.ecommerceproject.entity.Account;

import java.util.Optional;

@Slf4j
@Service
@Transactional
public class AccountService implements UserDetailsService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AccountDAO accountDAO;

    public String createAccount(AccountDTO dto) {
        log.trace("Регистрация: проверка доступности логина");

        Optional<Account> existingAccount =
                accountDAO.findAccountByUsername(dto.getUsername());

        if (existingAccount.isPresent()) {
            log.debug("Регистрация отклонена: логин уже занят");
            return "Username already exists";
        }

        Account account = new Account();
        account.setUsername(dto.getUsername());
        account.setPassword(passwordEncoder.encode(dto.getPassword()));

        log.trace("Регистрация: передача аккаунта в DAO для сохранения");
        accountDAO.saveAccount(account);

        log.trace("Регистрация: вызов DAO завершён");
        return "createAccount";
    }

    public String deleteAccount(Account account) {
        log.trace("Удаление аккаунта: передача запроса в DAO");
        accountDAO.deleteAccount(account);

        log.trace("Удаление аккаунта: вызов DAO завершён");
        return "Account deleted";
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        log.trace("Загрузка пользователя: поиск учётной записи");

        Optional<Account> account = accountDAO.findAccountByUsername(username);

        if (account.isEmpty()) {
            log.debug("Загрузка пользователя завершена: учётная запись не найдена");
            throw new UsernameNotFoundException("Пользователь не найден");
        }

        log.trace("Учётная запись найдена и передаётся Spring Security");
        return account.get();
    }
}