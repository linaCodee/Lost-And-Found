package wp.finki.ukim.mk.lost_and_found.service;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import wp.finki.ukim.mk.lost_and_found.model.Item;
import wp.finki.ukim.mk.lost_and_found.model.Location;
import wp.finki.ukim.mk.lost_and_found.model.User;
import wp.finki.ukim.mk.lost_and_found.model.enums.ItemStatus;

import java.time.LocalDate;
import java.util.List;

public interface ItemService {
    List<Item> listAll();
    Item findById(Long id);
    Item create(String title, String description, String place, MultipartFile image, LocalDate date, Long locationId, String phoneNumber, User user);
    Item update(Long id, String title, String description, String place, MultipartFile image, LocalDate date, Long locationId, String phoneNumber);
    Item delete(Long id);
    String saveImage(MultipartFile file);
    Item found(Long id);
    Page<Item> findPage(String title, String description, ItemStatus itemStatus, LocalDate date, Long locationId, int pageNum, int pageSize);
}
