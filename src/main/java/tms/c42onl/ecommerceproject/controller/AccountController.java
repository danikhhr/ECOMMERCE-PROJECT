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
    public String showProfile(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession();

        if(session.getAttribute("account") == null){
            return "";
        }

        String token = session.getAttribute("token").toString();
        if(token == null){
            token = UUID.randomUUID().toString();
            session.setAttribute("token", token);
        }

        model.addAttribute("token", token);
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
    public String deleteAccountе(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession();

        if(session.getAttribute("account") == null){
            return "";
        }

        Account account = (Account)session.getAttribute("account");

        String message = accountService.deleteAccount(account);
        log.debug(message);

        model.addAttribute("message", message);
        session.invalidate();

        return "deleteAccount";
    }
}
