package com.example.springdi;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

    @Transactional
    public void transferMoney(int fromId, int toId, double amount) {
        Transaction tx = null;
        Session session = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Account from = session.get(Account.class, fromId);
            Account to = session.get(Account.class, toId);

            if (from == null || to == null) {
                throw new RuntimeException("Account not found");
            }
            if (from.getBalance() < amount) {
                throw new RuntimeException("Insufficient funds");
            }

            from.setBalance(from.getBalance() - amount);
            to.setBalance(to.getBalance() + amount);

            session.merge(from);
            session.merge(to);

            TransactionRecord record = new TransactionRecord(fromId, toId, amount);
            session.persist(record);

            tx.commit();
            System.out.println("Transfer successful: " + amount + " from " + from.getName() + " to " + to.getName());
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                try {
                    tx.rollback();
                } catch (Exception ex) {
                    System.err.println("Rollback failed: " + ex.getMessage());
                }
            }
            System.err.println("Transaction failed: " + e.getMessage());
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }
}
