package com.example.demospringboot.repository;

import com.example.demospringboot.entity.History;
import java.util.List;

public interface TransactionHistory {
    void addHistory(History history);
    List<History> getAllHistory();
    List<History> getHistoryByDonaturId(int donaturId);
    History getHistoryById(int id);
}

