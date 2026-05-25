package spring_boot.session08bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot.session08bai3.model.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
