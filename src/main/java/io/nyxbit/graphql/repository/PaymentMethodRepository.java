package io.nyxbit.graphql.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.nyxbit.graphql.model.PaymentMethod;

public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {
}
