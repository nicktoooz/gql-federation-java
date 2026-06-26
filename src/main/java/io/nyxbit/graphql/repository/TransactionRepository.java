package io.nyxbit.graphql.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import io.nyxbit.graphql.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
  List<Transaction> findByUserId(Long id);

  List<Transaction> findByUserIdIn(List<Long> userIds);

  Optional<Transaction> findByUid(String uid);
}
