package com.klef.fsad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.model.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {

}