package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;
import tms.c42onl.ecommerceproject.entity.Account;

import java.util.Optional;

@Repository
@Transactional
public class AccountDAO {

    @Autowired
    SessionFactory sessionFactory;

    public Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public void deleteAccount(Account account) {
        getSession().remove(account);
    }

    public void saveAccount(Account account) {
        getSession().persist(account);
    }

    public Optional<Account> findAccountByUsername(String username) {
        return Optional.ofNullable(getSession()
                .createQuery("from Account where username =:username", Account.class)
                .setParameter("username", username)
                .uniqueResult());
    }
}
