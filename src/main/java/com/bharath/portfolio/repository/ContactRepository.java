package com.bharath.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bharath.portfolio.model.Contact;
import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByNameContainingIgnoreCase(String name);

}