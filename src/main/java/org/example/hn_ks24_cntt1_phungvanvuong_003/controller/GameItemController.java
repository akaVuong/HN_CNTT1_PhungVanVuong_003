package org.example.hn_ks24_cntt1_phungvanvuong_003.controller;

import org.example.hn_ks24_cntt1_phungvanvuong_003.model.GameItem;
import org.example.hn_ks24_cntt1_phungvanvuong_003.repository.GameItemRepository;
import org.example.hn_ks24_cntt1_phungvanvuong_003.repository.RarityRepository;
import org.example.hn_ks24_cntt1_phungvanvuong_003.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/items")
public class GameItemController {
    @Autowired
    private GameItemRepository itemRepo;

    @Autowired
    private RarityRepository rarityRepo;

//    @Autowired
    private FileService fileService;

    @GetMapping
    public String list(Model model, @RequestParam(defaultValue = "0") int page){
        Page<GameItem> items = itemRepo.findAll(PageRequest.of(page, 5));

        model.addAttribute("items", items);
        return "item-list";
    }


    @GetMapping("/create")
    public String createForm(Model model){
        model.addAttribute("item", new GameItem());
        model.addAttribute("rarities", rarityRepo.findAll());
        return "item-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute GameItem item, @RequestParam("file")MultipartFile file) throws Exception{
        if(!file.isEmpty()){
            String fileName = fileService.saveFile(file);
            item.setItemImage(fileName);
        }
        itemRepo.save(item);
        return "redirect:/items";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        itemRepo.deleteById(id);
        return "redirect:/items";
    }


}
