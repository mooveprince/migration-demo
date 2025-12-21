package com.moove.sandbox.demo.repo;

import com.moove.sandbox.demo.entity.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface UserRepository extends ListCrudRepository<User, UUID> {
}
