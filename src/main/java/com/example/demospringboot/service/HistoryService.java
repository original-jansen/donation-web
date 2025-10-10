package com.example.demospringboot.service;

import com.example.demospringboot.entity.History;
import com.example.demospringboot.repository.HistoryRepository;
import com.example.demospringboot.repository.TransactionHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoryService implements TransactionHistory {

    @Autowired
    private HistoryRepository historyRepository;

    @Override
    public void addHistory(History history) {
        historyRepository.save(history);
    }

    @Override
    public List<History> getAllHistory() {
        return historyRepository.findAll();
    }

    @Override
    public List<History> getHistoryByDonaturId(int donaturId) {
        return historyRepository.findByDonaturId(donaturId);
    }

    @Override
    public History getHistoryById(int id) {
        return historyRepository.findById(id).orElse(null);
    }

    public void clearAllHistory() {
        historyRepository.deleteAll();
    }
}
