package com.fif.services.impl;

import com.fif.entity.customerModel;
import com.fif.services.customerService;

import java.util.ArrayList;
import java.util.List;

public class customerServiceImpl implements customerService {

    @Override
    public List<customerModel> getAllCustomer() {

        List<customerModel> customers = new ArrayList<>();

        customers.add(new customerModel(
                1L,
                "Andi Saputra",
                "081111111111",
                "Modal Usaha"));

        customers.add(new customerModel(
                2L,
                "Budi Santoso",
                "082222222222",
                "Renovasi Rumah"));

        customers.add(new customerModel(
                3L,
                "Siti Rahma",
                "083333333333",
                "Pendidikan"));

        customers.add(new customerModel(
                4L,
                "Rina Putri",
                "084444444444",
                "Konsumtif"));

        return customers;
    }
}