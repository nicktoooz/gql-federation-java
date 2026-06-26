package io.nyxbit.graphql;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import io.nyxbit.graphql.model.PaymentMethod;
import io.nyxbit.graphql.model.Transaction;
import io.nyxbit.graphql.model.User;
import io.nyxbit.graphql.model.UserPaymentMethod;
import io.nyxbit.graphql.repository.PaymentMethodRepository;
import io.nyxbit.graphql.repository.TransactionRepository;
import io.nyxbit.graphql.repository.UserPaymentMethodRepository;
import io.nyxbit.graphql.repository.UserRepository;

@Component
public class DataLoader implements CommandLineRunner {

  private final UserRepository userRepository;
  private final TransactionRepository transactionRepository;
  private final PaymentMethodRepository paymentMethodRepository;
  private final UserPaymentMethodRepository userPaymentMethodRepository;

  public DataLoader(UserRepository userRepository, TransactionRepository transactionRepository,
      PaymentMethodRepository paymentMethodRepository, UserPaymentMethodRepository userPaymentMethodRepository) {
    this.userRepository = userRepository;
    this.transactionRepository = transactionRepository;
    this.paymentMethodRepository = paymentMethodRepository;
    this.userPaymentMethodRepository = userPaymentMethodRepository;

  }

  @Override
  public void run(String... args) throws Exception {
    User user1 = new User();
    user1.setEmail("john.doe@example.com");
    user1.setUid("9x2WrnTQxMQ16mOvXYDx8LF4");
    user1.setUsername("john.doe");
    user1.setFirstName("John");
    user1.setLastName("Doe");

    User user2 = new User();
    user2.setEmail("jane.doe@example.com");
    user2.setUid("AMJe5Zqqpn64smN7Z6aiTPBg");
    user2.setUsername("jane.doe");
    user2.setFirstName("Jane");
    user2.setLastName("Doe");

    userRepository.saveAll(List.of(user1, user2));

    PaymentMethod method1 = new PaymentMethod();
    method1.setUid("DcsueKy1bHj39o2jhckhhM3v");
    method1.setName("Bank");
    paymentMethodRepository.save(method1);

    UserPaymentMethod userPaymentMethod1 = new UserPaymentMethod();
    userPaymentMethod1.setUid("cRLoXZIj3Kx87yL2HmYdOVBP");
    userPaymentMethod1.setPaymentMethod(method1);
    userPaymentMethodRepository.save(userPaymentMethod1);

    Transaction transaction1 = new Transaction();
    transaction1.setUid("w7mZsagcaaqd1J84JwDn01Xp");
    transaction1.setUser(user1);
    transaction1.setAmount(200.00);
    transaction1.setUserPaymentMethod(userPaymentMethod1);
    transaction1.setTransactionId("NYX_25062026034810");
    transactionRepository.save(transaction1);
  }

}