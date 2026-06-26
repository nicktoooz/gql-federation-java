package io.nyxbit.graphql.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.graphql.data.federation.EntityMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import io.nyxbit.graphql.model.Transaction;
import io.nyxbit.graphql.repository.TransactionRepository;

@Controller
public class TransactionController {

  private static final Logger log = LoggerFactory.getLogger(TransactionController.class);

  private final TransactionRepository transactionRepository;

  public TransactionController(TransactionRepository transactionRepository) {
    this.transactionRepository = transactionRepository;
  }

  @SchemaMapping(typeName = "Transaction", field = "id")
  public String id(Transaction transaction) {
    return transaction.getUid();
  }

  @QueryMapping(name = "transactions")
  public List<Transaction> transactions() {
    return transactionRepository.findAll();
  }

  @EntityMapping
  public Optional<Transaction> transaction(Transaction transaction) {
    return transactionRepository.findByUid(transaction.getUid());
  }

  @QueryMapping(name = "transaction")
  public Optional<Transaction> getTransaction(@Argument String uid) {
    return transactionRepository.findByUid(uid);
  }

}