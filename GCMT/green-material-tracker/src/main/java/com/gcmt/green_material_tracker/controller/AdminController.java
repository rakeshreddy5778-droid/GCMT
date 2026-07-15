package com.gcmt.green_material_tracker.controller;
import com.gcmt.green_material_tracker.model.Material;
import com.gcmt.green_material_tracker.service.MaterialService;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.io.*;
import java.nio.charset.StandardCharsets;
@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private MaterialService materialService;
    @GetMapping({"", "/"})
    public String adminHome() {
        return "admin/import";
    }
    @PostMapping("/import")
    public String importCsv(@RequestParam("file") MultipartFile file, RedirectAttributes ra) {
        if (file.isEmpty()) {
            ra.addFlashAttribute("err", "No file selected");
            return "redirect:/admin";
        }
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            CSVParser parser = CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .withTrim()
                    .withAllowMissingColumnNames()
                    .parse(br);
            for (CSVRecord rec : parser) {
                Material m = new Material();
                m.setName(rec.get("name"));
                m.setCategory(rec.get("category"));
                m.setSubstituteFor(rec.get("substitute_for"));
                m.setCostPerUnit(safeDouble(rec.get("cost_per_unit")));
                m.setUnit(rec.get("unit"));
                m.setEcoScore(safeInt(rec.get("eco_score")));
                m.setStrength(rec.get("strength"));
                m.setDurability(rec.get("durability"));
                m.setEnvBenefit(rec.get("env_benefit"));
                m.setAvailability(rec.get("availability"));
                m.setSupplier(rec.get("supplier"));
                m.setRating(safeDouble(rec.get("rating")));
                m.setImageFilename(rec.get("image_filename"));
                m.setBuyLink(rec.get("buy_link"));
                materialService.add(m);
            }
            ra.addFlashAttribute("msg", "Import successful");
        } catch (Exception ex) {
            ra.addFlashAttribute("err", "Import failed: " + ex.getMessage());
        }
        return "redirect:/admin";
    }
    private double safeDouble(String s) {
        try {
            return Double.parseDouble(s.trim().replace("\"", ""));
        } catch (Exception e) {
            return 0.0;
        }
    }
    private int safeInt(String s) {
        try {
            return Integer.parseInt(s.trim().replace("\"", ""));
        } catch (Exception e) {
            return 0;
        }
    }
}