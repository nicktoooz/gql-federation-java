package io.nyxbit.graphql.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transaction")
public class Transaction {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  private String uid;

  @Column(name = "transaction_id")
  private String transactionId;

  private double amount;

  @OneToOne
  @JoinColumn(name = "user_payment_method_id", referencedColumnName = "id")
  private UserPaymentMethod userPaymentMethod;

  @OneToOne
  @JoinColumn(name = "user_id", referencedColumnName = "id")
  private User user;

  public long getId() {
    return id;
  }

  public long setId(long id) {
    return this.id = id;
  }

  public String getUid() {
    return this.uid;
  }

  public String setUid(String uid) {
    return this.uid = uid;
  }

  public String getTransactionId() {
    return this.transactionId;
  }

  public String setTransactionId(String id) {
    return this.transactionId = id;
  }

  public User getUser() {
    return this.user;
  }

  public User setUser(User user) {
    return this.user = user;
  }

  public UserPaymentMethod getUserPaymentMethod() {
    return this.userPaymentMethod;
  }

  public UserPaymentMethod setUserPaymentMethod(UserPaymentMethod paymentMethod) {
    return this.userPaymentMethod = paymentMethod;
  }

  public double getAmount() {
    return this.amount;
  }

  public double setAmount(double amount) {
    return this.amount = amount;
  }
}
