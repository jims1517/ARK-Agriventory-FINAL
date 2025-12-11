package com.nav.agriventory.repositories;

import com.nav.agriventory.models.SalesTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<SalesTransaction, Integer> {}
