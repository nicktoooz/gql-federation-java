package io.nyxbit.graphql.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_method")
public class PaymentMethod {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  private String uid;

  private String name;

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

  public String getName() {
    return this.name;
  }

  public String setName(String name) {
    return this.name = name;
  }
}
