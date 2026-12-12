package tms.c42onl.ecommerceproject.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tms.c42onl.ecommerceproject.dto.AccountDTO;
import tms.c42onl.ecommerceproject.entity.Account;
import tms.c42onl.ecommerceproject.service.AccountService;

import java.io.IOException;
import java.util.UUID;


@Slf4j
@Controller
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping("/account/delete")
    public String showProfile() {
        return "deleteAccount";
    }

//    @DeleteMapping("/account/delete")
//    public String deleteAccount(@RequestParam AccountDTO dto, Model model) {
//        String message = accountService.deleteAccount(dto);
//        log.debug(message);
//
//        model.addAttribute("message", message);
//
//        return "redirect:/account";
//    }

    @DeleteMapping("/account/delete")
    public String deleteAccount(HttpSession session, Model model) {
        log.trace("Проверяется наличие аккаунта в текущей сессии");

        Account account = (Account) session.getAttribute("account");

        if (account == null) {
            log.debug("Удаление отклонено: в сессии отсутствует аккаунт");
            return "redirect:/login";
        }

        log.trace("Для удаления выбран аккаунт из текущей сессии");

        String message = accountService.deleteAccount(account);
        model.addAttribute("message", message);

        if ("Account has been deleted".equals(message)) {
            log.debug("Учётная запись удалена");
            session.invalidate();
            log.trace("Сессия пользователя завершена");
        }

        return "deleteAccount";
    }
}
