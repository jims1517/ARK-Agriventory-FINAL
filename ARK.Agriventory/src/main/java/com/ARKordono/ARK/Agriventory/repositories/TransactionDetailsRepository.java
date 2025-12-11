package com.nav.agriventory.repositories;

import com.nav.agriventory.models.TransactionDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionDetailsRepository extends JpaRepository<TransactionDetails, Integer> {}
