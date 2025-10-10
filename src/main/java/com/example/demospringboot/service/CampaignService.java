package com.example.demospringboot.service;

import com.example.demospringboot.entity.Campaign;
import com.example.demospringboot.entity.Donatur;
import com.example.demospringboot.entity.History;
import com.example.demospringboot.entity.User;
import com.example.demospringboot.entity.Yayasan;
import com.example.demospringboot.repository.CampaignRepository;
import com.example.demospringboot.repository.HistoryRepository;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;


@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;
    private final HistoryRepository historyRepository;
    
    @Autowired
    private UserService userService;


    @Autowired
    public CampaignService(CampaignRepository campaignRepository, HistoryRepository historyRepository) {
        this.campaignRepository = campaignRepository;
        this.historyRepository = historyRepository;
    }

    // Method untuk mendonasi
    public Campaign donateToCampaign(int campaignId, String username, double amount) {
        Campaign campaign = getCampaignById(campaignId);
        Donatur donatur = (Donatur) userService.findUserByUsername(username);
    
        if (donatur == null) {
            throw new IllegalArgumentException("Donatur tidak ditemukan dengan username: " + username);
        }
    
        if (!campaign.isActive()) {
            throw new IllegalArgumentException("Campaign tidak aktif untuk menerima donasi.");
        }
    
        // Update jumlah donasi terkumpul pada campaign
        campaign.setCollectedAmount(campaign.getCollectedAmount() + amount);
        if (campaign.getCollectedAmount() >= campaign.getTargetAmount()) {
            campaign.setActive(false);
        }
        campaignRepository.save(campaign);
    
        // Simpan riwayat donasi
        History history = new History(donatur, campaign, amount, LocalDateTime.now());
        history.setDonatur(donatur); 
        history.setCampaign(campaign); 
        history.setAmount(amount); 
        history.setDonationDate(LocalDateTime.now()); 
        historyRepository.save(history);
    
        return campaign;
    }
    
   

    

    public List<Campaign> getCampaignsByYayasan(Yayasan owner) {
        return campaignRepository.findByOwner(owner);
    }

    

    public List<Campaign> getActiveCampaigns() {
        return campaignRepository.findByActive(true);
    }

    public Campaign addCampaign(Campaign campaign) {
        if (campaign.getTargetAmount() <= 0) {
            throw new IllegalArgumentException("Target donasi harus lebih dari 0.");
        }
        if (campaign.getTitle() == null || campaign.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Judul kampanye tidak boleh kosong.");
        }
        if (campaign.getDescription() == null || campaign.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("Deskripsi kampanye tidak boleh kosong.");
        }
        return campaignRepository.save(campaign);
    }

    public Campaign getCampaignById(int id) {
        return campaignRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Campaign tidak ditemukan!"));
    }

    public Campaign donateToCampaign(int campaignId, double amount) {
        Campaign campaign = getCampaignById(campaignId);
        

        if (!campaign.isActive()) {
            throw new IllegalArgumentException("Campaign tidak aktif untuk menerima donasi.");
        }

        campaign.setCollectedAmount(campaign.getCollectedAmount() + amount);
        if (campaign.getCollectedAmount() >= campaign.getTargetAmount()) {
            campaign.setActive(false);
        }

        return campaignRepository.save(campaign);
    }

    public void deleteCampaign(int campaignId, Yayasan owner) {
        Campaign campaign = getCampaignById(campaignId);

        if (!campaign.getOwner().equals(owner)) {
            throw new IllegalArgumentException("Anda tidak memiliki akses untuk menghapus kampanye ini.");
        }

        campaignRepository.delete(campaign);
    }

    public Campaign updateCampaign(int campaignId, Campaign updatedCampaign, Yayasan owner) {
        Campaign campaign = getCampaignById(campaignId);

        if (!campaign.getOwner().equals(owner)) {
            throw new IllegalArgumentException("Anda tidak memiliki akses untuk mengedit kampanye ini.");
        }

        if (updatedCampaign.getTitle() != null && !updatedCampaign.getTitle().trim().isEmpty()) {
            campaign.setTitle(updatedCampaign.getTitle());
        }
        if (updatedCampaign.getDescription() != null && !updatedCampaign.getDescription().trim().isEmpty()) {
            campaign.setDescription(updatedCampaign.getDescription());
        }
        if (updatedCampaign.getTargetAmount() > 0) {
            campaign.setTargetAmount(updatedCampaign.getTargetAmount());
        }

        return campaignRepository.save(campaign);
    }

    public Campaign deactivateCampaign(int campaignId, Yayasan owner) {
        Campaign campaign = getCampaignById(campaignId);

        if (!campaign.getOwner().equals(owner)) {
            throw new IllegalArgumentException("Anda tidak memiliki akses untuk menonaktifkan kampanye ini.");
        }

        campaign.setActive(false);
        return campaignRepository.save(campaign);
    }

    public long getTotalCampaigns() {
        return campaignRepository.count();
    }

    public double getTotalDonations() {
        return campaignRepository.findAll().stream()
                .mapToDouble(Campaign::getCollectedAmount)
                .sum();
    }

    public long getTotalActiveCampaigns() {
        return campaignRepository.findByActive(true).size();
    }

    public long getTotalCompletedCampaigns() {
        return campaignRepository.findAll().stream()
                .filter(campaign -> !campaign.isActive())
                .count();
    }
    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }
    
    @Transactional
    public void deleteCampaignByAdmin(int campaignId) {
    // Cari campaign yang akan dihapus
    Campaign campaign = campaignRepository.findById(campaignId)
            .orElseThrow(() -> new IllegalArgumentException("Campaign tidak ditemukan!"));

    // Hapus semua history terkait campaign
    List<History> relatedHistories = historyRepository.findByCampaignId(campaignId);
    for (History history : relatedHistories) {
        historyRepository.delete(history);
    }

    // Setelah history dihapus, hapus campaign
    campaignRepository.delete(campaign);
}


    
    

}
