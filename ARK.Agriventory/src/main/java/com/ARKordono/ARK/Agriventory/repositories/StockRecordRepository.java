package com.nav.agriventory.repositories;

import com.nav.agriventory.models.StockRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRecordRepository extends JpaRepository<StockRecord, Integer> {}
