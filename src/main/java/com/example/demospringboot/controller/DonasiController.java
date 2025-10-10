package com.example.demospringboot.controller;

import com.example.demospringboot.entity.*;
import com.example.demospringboot.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@Controller
@RequestMapping("/donasi")
public class DonasiController {

    
    private final CampaignService campaignService;
    private final UserService userService;
    private final HistoryService historyService;

    @Autowired
    public DonasiController(CampaignService campaignService, UserService userService, HistoryService historyService) {
        this.campaignService = campaignService;
        this.userService = userService;
        this.historyService = historyService;
    }

    // Halaman Login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Proses Login
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, Model model) {
        User user = userService.authenticate(username, password);

    if (user != null) {
        String loginMessage = "";
        user.displayLoginMessage(); // Panggil metode abstrak untuk mendapatkan pesan

        // Sesuaikan pesan login berdasarkan jenis user
        if (user instanceof Admin) {
            loginMessage = "Login berhasil! Selamat datang, " + user.getUsername() + ".";
            model.addAttribute("username", username);
            model.addAttribute("loginMessage", loginMessage);
            return "redirect:/donasi/dashboard-admin?username=" + username + "&message=" + loginMessage;
        } else if (user instanceof Yayasan) {
            loginMessage = "Login berhasil! Selamat datang, " + user.getUsername() + ".";
            model.addAttribute("username", username);
            model.addAttribute("loginMessage", loginMessage);
            return "redirect:/donasi/index-yayasan?username=" + username + "&message=" + loginMessage;
        } else if (user instanceof Donatur) {
            loginMessage = "Login berhasil! Selamat datang, " + user.getUsername() + ".";
            model.addAttribute("username", username);
            model.addAttribute("loginMessage", loginMessage);
            return "redirect:/donasi/dashboard-donatur?username=" + username + "&message=" + loginMessage;
        } else {
            model.addAttribute("error", "Tipe user tidak valid");
            return "/donasi/login";
        }
    } else {
        model.addAttribute("error", "Username atau Password Salah");
        return "/donasi/login";
    }
}
   


    @GetMapping("/dashboard-admin")
    public String adminDashboard(Model model) {
    long totalCampaigns = campaignService.getTotalCampaigns();
    double totalDonations = campaignService.getTotalDonations();
    long totalActiveCampaigns = campaignService.getTotalActiveCampaigns();
    long totalCompletedCampaigns = campaignService.getTotalCompletedCampaigns();

    // Add stats to the model
    model.addAttribute("totalCampaigns", totalCampaigns);
    model.addAttribute("totalDonations", totalDonations);
    model.addAttribute("totalActiveCampaigns", totalActiveCampaigns);
    model.addAttribute("totalCompletedCampaigns", totalCompletedCampaigns);

    // Explicitly set the "page" attribute
    model.addAttribute("page", "dashboard-admin");

    return "dashboard-admin"; // Name of the template
}

    
    // Dashboard Yayasan
    @GetMapping("/index-yayasan")
    public String yayasanDashboard(@RequestParam("username") String username, Model model) {
        User user = userService.findUserByUsername(username);
        if (user instanceof Yayasan) {
            Yayasan yayasan = (Yayasan) user;
            List<Campaign> campaigns = campaignService.getCampaignsByYayasan(yayasan);
            model.addAttribute("campaigns", campaigns);
            model.addAttribute("username", username);
            return "dashboard-yayasan";
        }
        model.addAttribute("error", "Akses ditolak.");
        return "login";
    }
    
    


    // Dashboard Donatur
    @GetMapping("/dashboard-donatur")
    public String donaturDashboard(@RequestParam("username") String username, Model model) {
        List<Campaign> campaigns = campaignService.getActiveCampaigns();
        model.addAttribute("campaigns", campaigns);
        model.addAttribute("username", username);
        return "dashboard-donatur";
    }

    // Halaman Campaign untuk Donatur
    @GetMapping("/campaign")
    public String getAllCampaigns(@RequestParam(name = "username", required = false) String username, Model model) {
    if (username != null) {
        User user = userService.findUserByUsername(username);
        if (user != null) {
            System.out.println("User ID: " + user.getId());
            model.addAttribute("userId", user.getId()); // Tambahkan userId ke model
        }
        model.addAttribute("username", username);
    }

    List<Campaign> campaigns = campaignService.getActiveCampaigns();
    model.addAttribute("campaigns", campaigns);
    return "campaign";
    }


    // Proses Donasi pada Campaign
    @PostMapping("/campaign/donate")
    public String donateToCampaign(
        @RequestParam("user_id") int userId,
        @RequestParam("campaign_id") int campaignId,
        @RequestParam("jumlah") double jumlah,
        @RequestParam("username") String username,
        Model model) {

    try {
        campaignService.donateToCampaign(campaignId, username, jumlah);
        model.addAttribute("message", "Donasi berhasil pada campaign!");
    } catch (Exception e) {
        model.addAttribute("error", "Donasi gagal: " + e.getMessage());
    }

    return "redirect:/donasi/campaign?username=" + username;
    }



    @PostMapping("/index-yayasan/add-campaign")
    public String addCampaign(
        @RequestParam("username") String username,
        @RequestParam("title") String title,
        @RequestParam("description") String description,
        @RequestParam("targetAmount") double targetAmount,
        Model model) {

    User user = userService.findUserByUsername(username);

    if (user instanceof Yayasan) {
        Yayasan yayasan = (Yayasan) user;

        // Buat dan simpan campaign baru
        Campaign campaign = new Campaign(title, description, targetAmount, 0, true, yayasan);
        campaignService.addCampaign(campaign);

        model.addAttribute("message", "Campaign berhasil ditambahkan!");
        return "redirect:/donasi/index-yayasan?username=" + username;
    }

    model.addAttribute("error", "Akses ditolak.");
    return "login";
    }


    @GetMapping("/manage-campaigns")
    public String manageCampaigns(Model model) {
    List<Campaign> campaigns = campaignService.getAllCampaigns(); // Tambahkan method di service untuk mendapatkan semua kampanye
    model.addAttribute("campaigns", campaignService.getAllCampaigns());
    model.addAttribute("page", "manage-campaigns");
    return "dashboard-admin"; // Nama template untuk manajemen kampanye
    }

    @PostMapping("/delete-campaign")
    public String deleteCampaign(@RequestParam int campaignId, Model model) {
    try {
        campaignService.deleteCampaignByAdmin(campaignId);
        model.addAttribute("message", "Campaign berhasil dihapus!");
    } catch (Exception e) {
        model.addAttribute("error", "Gagal menghapus campaign: " + e.getMessage());
    }
    return "redirect:/donasi/manage-campaigns";
    }


    @GetMapping("/manage-users")
    public String manageUsers(Model model) {
        List<User> users = userService.getAllUsers(); // Ambil semua pengguna
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("page", "manage-users");
    return "dashboard-admin";
    }


    @PostMapping("/delete-user")
    public String deleteUser(@RequestParam int userId) {
    userService.deleteUserById(userId); // Buat method untuk menghapus pengguna
    return "redirect:/donasi/manage-users";
    }

    @GetMapping("/history")
    public String getDonationHistory(@RequestParam(value = "username") String username, Model model) {
    User user = userService.findUserByUsername(username);

    if (user instanceof Donatur) {
        Donatur donatur = (Donatur) user;
        List<History> historyList = historyService.getHistoryByDonaturId(donatur.getId());

        // Debug log untuk memastikan data donationDate ada
        for (History history : historyList) {
            System.out.println("History ID: " + history.getId());
            System.out.println("Donation Date: " + history.getDonationDate());
        }

        model.addAttribute("historyList", historyList);
        model.addAttribute("username", username);
        return "donation-history";
    } else {
        model.addAttribute("error", "Hanya donatur yang memiliki riwayat donasi.");
        return "error-page";
    }
    }

    // Endpoint untuk registrasi Donatur
    @PostMapping("/register")
    public String registerDonatur(
    @RequestParam("username") String username,@RequestParam("password") String password,@RequestParam("phoneNumber") String phoneNumber,Model model) {

    Donatur donatur = new Donatur();
    donatur.setUsername(username);
    donatur.setPassword(password);
    donatur.setPhoneNumber(phoneNumber);

    try {
        userService.registerDonatur(donatur);
        model.addAttribute("success", "Donatur berhasil diregistrasi. Silakan login.");
    } catch (IllegalArgumentException e) {
        model.addAttribute("error", e.getMessage());
    }
    return "login"; // Kembali ke halaman login
}

    @GetMapping("/register-yayasan")
    public String showRegisterYayasanPage(Model model) {
    model.addAttribute("page", "register-yayasan");
    return "dashboard-admin"; // Render halaman dashboard-admin.html
}

    @PostMapping("/register-yayasan")
    public String registerYayasan(@ModelAttribute Yayasan yayasan, Model model) {
    try {
        userService.registerYayasan(yayasan);
        model.addAttribute("success", "Akun Yayasan berhasil diregistrasi.");
    } catch (IllegalArgumentException e) {
        model.addAttribute("error", e.getMessage());
    }
    model.addAttribute("page", "register-yayasan");
    return "dashboard-admin";
}    
}