package com.example.hospitalmanagement.controllers;
import com.example.hospitalmanagement.models.Bill;
import com.example.hospitalmanagement.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping
    public List<Bill> getBills() {
        System.out.println("Fetching all bills");
        return billService.getBills();
    }

    @PostMapping
    public Bill createBill(@RequestBody Bill bill) {
        System.out.println("Creating a new Bill");
        return billService.createBill(bill);
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id) {
        System.out.println("Fetching a Bill by id");
        return billService.getBillById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBillById(@PathVariable Long id) {
        System.out.println("Deleting a Bill by id");
        billService.deleteBillById(id);
    }

    @PutMapping("/{id}")
    public void updateBill(@PathVariable Long id, @RequestBody Bill bill) {
        System.out.println("Updating a Bill by id");
        billService.updateBill(id,bill);
    }
}
