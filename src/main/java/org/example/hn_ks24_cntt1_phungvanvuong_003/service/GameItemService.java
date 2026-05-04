package org.example.hn_ks24_cntt1_phungvanvuong_003.service;

import org.example.hn_ks24_cntt1_phungvanvuong_003.model.GameItem;
import org.example.hn_ks24_cntt1_phungvanvuong_003.repository.GameItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class GameItemService {
    @Autowired
    private GameItemRepository repo;

    @Autowired
    private FileService fileService;

    public void save(GameItem item, MultipartFile file) throws Exception{
        if(!file.isEmpty()){
            String fileName = fileService.saveFile(file);
            item.setItemImage(fileName);
        }
        repo.save(item);
    }


}
