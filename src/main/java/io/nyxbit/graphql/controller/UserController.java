package io.nyxbit.graphql.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.graphql.data.federation.EntityMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import io.nyxbit.graphql.model.Transaction;
import io.nyxbit.graphql.model.User;
import io.nyxbit.graphql.repository.TransactionRepository;
import io.nyxbit.graphql.repository.UserRepository;

@Controller
public class UserController {

  private static final Logger log = LoggerFactory.getLogger(UserController.class);

  private final UserRepository userRepository;
  private final TransactionRepository transactionRepository;

  public UserController(UserRepository userRepository, TransactionRepository transactionRepository) {
    this.userRepository = userRepository;
    this.transactionRepository = transactionRepository;
  }

  @SchemaMapping(typeName = "User", field = "id")
  public String id(User user) {
    return user.getUid();
  }

  @QueryMapping(name = "users")
  public List<User> users() {
    return userRepository.findAll();
  }

  @QueryMapping(name = "user")
  public Optional<User> getUser(@Argument String uid) {
    return userRepository.findByUid(uid);
  }

  @EntityMapping
  public Optional<User> user(User user) {
    return userRepository.findByUid(user.getUid());
  }

  @BatchMapping(field = "transactions", typeName = "User")
  public Map<User, List<Transaction>> getTransactionsForUsers(List<User> users) {

    List<Long> userIds = users.stream().map(User::getId).collect(Collectors.toList());

    List<Transaction> allTransactions = transactionRepository.findByUserIdIn(userIds);

    return users.stream().collect(Collectors.toMap(
        user -> user,
        user -> allTransactions.stream()
            .filter(t -> t.getUser() != null && t.getUser().getId() == user.getId())
            .collect(Collectors.toList())));
  }
}
