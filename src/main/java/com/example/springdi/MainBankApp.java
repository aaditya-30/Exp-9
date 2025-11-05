package com.example.springdi;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainBankApp {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Account a1 = new Account("Alice", 1000);
            Account a2 = new Account("Bob", 500);

            session.persist(a1);
            session.persist(a2);

            tx.commit();
        }

        BankService bankService = new BankService();

        // Perform a valid transfer
        bankService.transferMoney(1, 2, 200);

        // Perform a failing transfer to test rollback
        bankService.transferMoney(1, 2, 2000);

        HibernateUtil.shutdown();
    }
}
