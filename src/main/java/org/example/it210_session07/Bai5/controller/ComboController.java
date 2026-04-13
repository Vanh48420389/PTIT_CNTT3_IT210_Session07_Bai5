package org.example.it210_session07.Bai5.controller;

import org.example.it210_session07.Bai5.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Controller("bai5ComboController")
@RequestMapping("/bai5/combo")
public class ComboController {

    private static List<Combo> comboList = new ArrayList<>();

    @ModelAttribute("availableFoods")
    public List<String> getAvailableFoods() {
        return Arrays.asList("Gà rán", "Khoai tây chiên", "Salad", "Coca Cola", "Kem");
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("combo", new Combo());
        return "Bai5/combo-add";
    }

    @PostMapping("/add")
    public String saveCombo(@ModelAttribute("combo") Combo combo,
                            @RequestParam("banner") MultipartFile file,
                            Model model) {

        if (combo.getItemList() == null || combo.getItemList().size() < 2) {
            model.addAttribute("error", "Siêu Combo phải bao gồm ít nhất 2 món ăn!");
            return "Bai5/combo-add";
        }

        if (!file.isEmpty()) {
            try {
                String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                File saveFile = new File("C:/RikkeiFood_Temp/", fileName);
                file.transferTo(saveFile);
                combo.setBannerName(fileName);
            } catch (IOException e) {
                model.addAttribute("error", "Lỗi lưu file banner!");
                return "Bai5/combo-add";
            }
        } else {
            model.addAttribute("error", "Vui lòng upload Banner cho Combo!");
            return "Bai5/combo-add";
        }

        comboList.add(combo);

        System.out.println("--- SIÊU COMBO MỚI ĐƯỢC TẠO ---");
        String jsonOutput = String.format(
                "{\n  \"comboName\": \"%s\",\n  \"itemList\": %s,\n  \"bannerName\": \"%s\"\n}",
                combo.getComboName(),
                "[\"" + String.join("\", \"", combo.getItemList()) + "\"]",
                combo.getBannerName()
        );
        System.out.println(jsonOutput);

        model.addAttribute("successMessage", "Tạo Siêu Combo thành công!");
        return "Bai5/combo-add";
    }
}
