package com.gcmt.green_material_tracker.controller;
import com.gcmt.green_material_tracker.model.Material;
import com.gcmt.green_material_tracker.service.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/materials")
public class MaterialController {
    @Autowired
    private MaterialService materialService;
    @GetMapping({"", "/"})
    public String list(Model model){
        List<Material> materials = materialService.findAll();
        model.addAttribute("materials", materials);
        return "materials";
    }
    @GetMapping("/search")
    public String search(@RequestParam(name="q", required=false) String q, Model model){
        List<Material> results = materialService.searchByKeyword(q);
        model.addAttribute("materials", results);
        model.addAttribute("query", q);
        return "materials";
    }
    @GetMapping("/{id}")
    public String details(@PathVariable("id") Long id, Model model){
        Material material = materialService.findById(id);
        if(material == null) return "redirect:/materials";
        model.addAttribute("material", material);
        // try to find traditional substitute match
        Material traditional = null;
        if(material.getSubstituteFor() != null && !material.getSubstituteFor().trim().isEmpty()){
            traditional = materialService.findFirstByNameContainingIgnoreCase(material.getSubstituteFor());
        }
        model.addAttribute("traditional", traditional);
        return "materialDetails";
    }
    @GetMapping("/compare")
    public String compare(@RequestParam(required=false) String p1,
                          @RequestParam(required=false) String p2,
                          @RequestParam(required=false) String p3,
                          Model model){

        List<Long> ids = new java.util.ArrayList<>();
        if(p1 != null) ids.add(Long.parseLong(p1));
        if(p2 != null) ids.add(Long.parseLong(p2));
        if(p3 != null) ids.add(Long.parseLong(p3));
        List<Material> items = materialService.findByIds(ids);
        model.addAttribute("materials", items);
        return "compare";
    }
}
