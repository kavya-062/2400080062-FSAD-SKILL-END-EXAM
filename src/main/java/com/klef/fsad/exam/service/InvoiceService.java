package com.klef.fsad.exam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository repo;

    // Add Invoice
    public Invoice addInvoice(Invoice invoice) {
        return repo.save(invoice);
    }

    // Get All Invoices
    public List<Invoice> getAllInvoices() {
        return repo.findAll();
    }
}