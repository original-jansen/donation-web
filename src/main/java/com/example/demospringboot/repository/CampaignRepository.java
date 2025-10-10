    package com.example.demospringboot.repository;

    import com.example.demospringboot.entity.Campaign;
    import com.example.demospringboot.entity.Yayasan;

    import org.springframework.data.jpa.repository.JpaRepository;
    import org.springframework.stereotype.Repository;

    import java.util.List;

    @Repository
    public interface CampaignRepository extends JpaRepository<Campaign, Integer>{
        List<Campaign> findByOwner(Yayasan owner); // Mendapatkan kampanye berdasarkan owner (Yayasan)
        List<Campaign> findByActive(boolean active); // Mendapatkan kampanye yang aktif
        
    }



