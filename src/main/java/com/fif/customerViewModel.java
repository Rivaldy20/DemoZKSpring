package com.fif;

import com.fif.entity.customerModel;
import com.fif.services.customerService;
import com.fif.services.impl.customerServiceImpl;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;

import java.util.List;
import java.util.stream.Collectors;

public class customerViewModel {

    private customerService service =
            new customerServiceImpl();

    private List<customerModel> customerList;
    private List<customerModel> filteredList;

    private String keyword;

    @Init
    public void init() {

        customerList = service.getAllCustomer();

        filteredList = customerList;
    }

    @Command
    @NotifyChange("filteredList")
    public void search() {

        if(keyword == null || keyword.isEmpty()) {
            filteredList = customerList;
            return;
        }

        filteredList =
                customerList.stream()
                        .filter(c ->
                                c.getNama()
                                        .toLowerCase()
                                        .contains(keyword.toLowerCase()))
                        .collect(Collectors.toList());
    }

    public List<customerModel> getFilteredList() {
        return filteredList;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
    public String getTest() {
        return "VIEWMODEL BERHASIL";
    }
}