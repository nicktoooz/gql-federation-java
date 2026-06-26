package io.nyxbit.graphql.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import io.nyxbit.graphql.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUid(String uid);
}