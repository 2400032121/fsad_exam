package com.klef.fsad.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.model.Invoice;
import com.klef.fsad.repository.InvoiceRepository;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository repo;

    public Invoice addInvoice(Invoice invoice)
    {
        return repo.save(invoice);
    }

    public List<Invoice> getAllInvoices()
    {
        return repo.findAll();
    }
}