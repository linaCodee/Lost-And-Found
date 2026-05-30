package wp.finki.ukim.mk.lost_and_found.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import wp.finki.ukim.mk.lost_and_found.model.Item;
import wp.finki.ukim.mk.lost_and_found.model.Location;
import wp.finki.ukim.mk.lost_and_found.model.User;
import wp.finki.ukim.mk.lost_and_found.model.enums.ItemStatus;
import wp.finki.ukim.mk.lost_and_found.model.exceptions.ItemNotFoundException;
import wp.finki.ukim.mk.lost_and_found.repository.ItemRepository;
import wp.finki.ukim.mk.lost_and_found.repository.LocationRepository;
import wp.finki.ukim.mk.lost_and_found.service.ItemService;
import wp.finki.ukim.mk.lost_and_found.service.LocationService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static wp.finki.ukim.mk.lost_and_found.service.FieldFilterSpecification.*;

@Service
@AllArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final LocationService locationService;
    private final ItemRepository itemRepository;


    @Override
    public List<Item> listAll() {
        return itemRepository.findAll();
    }

    @Override
    public Item findById(Long id) {
        return itemRepository.findById(id).orElseThrow(ItemNotFoundException::new);
    }

    @Override
    public Item create(String title, String description, String place, MultipartFile image, LocalDate date, Long locationId, String phoneNumber, User user) {
        String imageName=null;

        if (image!=null && !image.isEmpty()){
            try {
                String uploadDir="uploads/";
                Files.createDirectories(Paths.get(uploadDir));
                imageName=UUID.randomUUID()+"_"+image.getOriginalFilename();
                Path filePath=Paths.get(uploadDir+imageName);
                Files.write(filePath, image.getBytes());
            } catch (IOException e){
                throw new RuntimeException("Грешка при зачувување на сликата");
            }

        }

        Location location=locationService.findById(locationId);
        Item item=new Item(title, description,place,imageName,ItemStatus.LOST,date,location,phoneNumber, user);
        return itemRepository.save(item);
    }


    @Override
    public Item update(Long id, String title, String description, String place, MultipartFile image, LocalDate date, Long locationId, String phoneNumber) {
        Item item=itemRepository.findById(id).orElseThrow(ItemNotFoundException::new);

        item.setTitle(title);
        item.setDescription(description);
        item.setPlace(place);
        item.setDate(date);
        item.setPhoneNumber(phoneNumber);
        item.setLocation(locationService.findById(locationId));

        if (image!=null && !image.isEmpty()){
            try {
                String uploadDir="uploads/";
                Files.createDirectories(Paths.get(uploadDir));
                String imageName=UUID.randomUUID()+"_"+image.getOriginalFilename();
                Path filePath=Paths.get(uploadDir+imageName);
                Files.write(filePath,image.getBytes());
                item.setImage(imageName);
            } catch (IOException e){
                throw new RuntimeException("Грешка при зачувување на сликата");
            }
        }
        return itemRepository.save(item);
    }


    @Override
    public Item delete(Long id) {
        Item item=findById(id);
        itemRepository.delete(item);
        return item;
    }

    @Override
    public String saveImage(MultipartFile file)  {
        try {
            String uploadDir="src/main/resources/static/uploads/";
            String fileName= UUID.randomUUID()+"_"+file.getOriginalFilename();

            Path uploadPath= Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Path filePath=uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            return "/uploads/"+fileName;
        } catch (IOException e){
            throw new RuntimeException("Error saving image",e);
        }
    }

    @Override
    public Item found(Long id) {
        Item item=findById(id);
        if (item.getItemStatus()==ItemStatus.LOST){
            item.setItemStatus(ItemStatus.FOUND);
            return itemRepository.save(item);
        }
        return item;
    }

    @Override
    public Page<Item> findPage(String title, String description, ItemStatus itemStatus, LocalDate date, Long locationId, int pageNum, int pageSize) {
        Specification<Item> specification = Specification.allOf(
                filterContainsText(Item.class, "title", title),
                filterContainsText(Item.class, "description", description),
                greaterThan(Item.class, "date", date),
                filterEquals(Item.class, "location.id", locationId),
                filterEqualsV(Item.class, "itemStatus", itemStatus)
        );

        return this.itemRepository.findAll(
                specification,
                PageRequest.of(pageNum, pageSize, Sort.by(Sort.Direction.DESC, "title")));


    }
}
