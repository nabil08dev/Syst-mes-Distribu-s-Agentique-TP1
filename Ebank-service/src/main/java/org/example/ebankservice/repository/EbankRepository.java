package org.example.ebankservice.repository;


import org.example.ebankservice.entities.EbankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EbankRepository extends JpaRepository<EbankAccount, String > {
    List<EbankAccount>findByCustomerId(Long id);
}
