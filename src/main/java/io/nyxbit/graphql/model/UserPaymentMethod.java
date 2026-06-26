package io.nyxbit.graphql.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_payment_method")
public class UserPaymentMethod {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private String uid;

  @OneToOne
  @JoinColumn(name = "payment_method_id", referencedColumnName = "id")
  private PaymentMethod paymentMethod;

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

  public PaymentMethod getPaymentMethod() {
    return this.paymentMethod;
  }

  public PaymentMethod setPaymentMethod(PaymentMethod method) {
    return this.paymentMethod = method;
  }
}
