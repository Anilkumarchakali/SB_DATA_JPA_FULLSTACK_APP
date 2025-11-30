package jpa.operation.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jpa.operation.entity.User;
/*
 * UserRepository works with the User entity.
 * The primary key type is Long.
 * Because it extends JpaRepository, it already has CRUD, pagination, and sorting methods.*/
public interface UserRepository extends JpaRepository<User, Integer>{

	// Derived query examples:
    List<User> findByUname(String uname);
    List<User> findByUemailContaining(String keyword);
    List<User> findByUnameStartsWith(String prefix);
    List<User> findByUemailEndingWith(String suffix);
}
