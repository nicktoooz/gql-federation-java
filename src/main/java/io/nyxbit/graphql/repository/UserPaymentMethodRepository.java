package io.nyxbit.graphql.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import io.nyxbit.graphql.model.UserPaymentMethod;

public interface UserPaymentMethodRepository extends JpaRepository<UserPaymentMethod, Long> {
}
