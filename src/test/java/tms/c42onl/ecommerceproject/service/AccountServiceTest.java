package tms.c42onl.ecommerceproject.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import tms.c42onl.ecommerceproject.dao.AccountDAO;
import tms.c42onl.ecommerceproject.entity.Account;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.mockito.Mockito.when;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    AccountDAO accountDAO;

    @InjectMocks
    AccountService accountService;

    @Test
    void deleteAccount() {
        Account account = new Account();
        account.setId(1L);
        account.setUsername("test1");
        account.setPassword("test1");

        when(accountDAO.findAccountByUsername(account.getUsername())).thenReturn(Optional.of(account));
        accountService.deleteAccount(account);

        assertTrue(accountDAO.findAccountByUsername(account.getUsername()).isPresent());
        assertNotNull(accountDAO.findAccountByUsername(account.getUsername()).get());
        assertEquals("test1", account.getUsername());
    }

    @Test
    void testDeleteAccount() {
        Account account = new Account();
        account.setId(1L);
        account.setUsername("test1");
        account.setPassword("test1");

        when(accountDAO.findAccountByUsername(account)).thenReturn(true);
        accountService.deleteAccount(account);

        assertTrue(accountDAO.findAccountByUsername(account));
        assertNotNull(accountDAO.findAccountByUsername(account.getUsername()).get());
        assertEquals("test1", account.getUsername());

    }
}