package wp.finki.ukim.mk.lost_and_found.web;

import lombok.AllArgsConstructor;
import org.springframework.boot.Banner;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import wp.finki.ukim.mk.lost_and_found.model.Item;
import wp.finki.ukim.mk.lost_and_found.model.User;
import wp.finki.ukim.mk.lost_and_found.model.enums.ItemStatus;
import wp.finki.ukim.mk.lost_and_found.service.ItemService;
import wp.finki.ukim.mk.lost_and_found.service.LocationService;

import java.time.LocalDate;

@Controller
@AllArgsConstructor
public class ItemController {
    private final LocationService locationService;
    private final ItemService itemService;

    @GetMapping("/")
    public String welcomePage(){
        return "Welcome";
    }

    @GetMapping("/lostAndFound")
    public String aboutUsPage(){
        return "about_us";
    }

    @GetMapping("/items/lost")
    public String getItemPage(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) ItemStatus itemStatus,
            @RequestParam(required = false) LocalDate date,
            @RequestParam(required = false) Long locationId,
            @RequestParam(defaultValue = "0") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            Model model
    ){
        Page<Item> items=itemService.findPage(title,description,ItemStatus.LOST,date,locationId,pageNum,pageSize);
        model.addAttribute("page", items);

        model.addAttribute("title",title);
        model.addAttribute("description",description);
        model.addAttribute("locationId",locationId);
        model.addAttribute("itemStatus",itemStatus);
        model.addAttribute("date",date);

        model.addAttribute("itemStatuses",ItemStatus.values());
        model.addAttribute("locations",locationService.listAll());

        return "lost";
    }

    @PostMapping("/items/delete/{id}")
    public String delete(@PathVariable Long id){
        itemService.delete(id);
        return "redirect:/items/lost";
    }

    @GetMapping("/items/details/{id}")
    public String details(@PathVariable Long id, Model model, @AuthenticationPrincipal User user){
        model.addAttribute("item",itemService.findById(id));
        model.addAttribute("currentUser",user);
        return "details";
    }

    @GetMapping("/items/founded")
    public String getFoundItems(@RequestParam(required = false) String title,
                                @RequestParam(required = false) String description,
                                @RequestParam(required = false) ItemStatus itemStatus,
                                @RequestParam(required = false) LocalDate date,
                                @RequestParam(required = false) Long locationId,
                                @RequestParam(defaultValue = "0") Integer pageNum,
                                @RequestParam(defaultValue = "10") Integer pageSize,
                                Model model){
        Page<Item> items=itemService.findPage(
                title,description,ItemStatus.FOUND,date,locationId,pageNum,pageSize
        );

        model.addAttribute("page",items);
        model.addAttribute("title",title);
        model.addAttribute("description",description);
        model.addAttribute("locationId",locationId);
        model.addAttribute("date", date);

        model.addAttribute("locations",locationService.listAll());
        model.addAttribute("itemStatuses",ItemStatus.values());

        return "found";
    }

    @GetMapping("/items/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        model.addAttribute("item",itemService.findById(id));
        model.addAttribute("itemStatuses",ItemStatus.values());
        model.addAttribute("locations",locationService.listAll());
        return "form";
    }

    @GetMapping("/items/add")
    public String add(Model model){
        model.addAttribute("itemStatuses",ItemStatus.values());
        model.addAttribute("locations",locationService.listAll());
        return "form";
    }

    @PostMapping("/items")
    public String saveItem(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String place,
            @RequestParam(required = false) MultipartFile image,
            @RequestParam LocalDate date,
            @RequestParam Long locationId,
            @RequestParam String phoneNumber,
            @AuthenticationPrincipal User user
    ){
        itemService.create(title,description,place,image,date,locationId,phoneNumber,user);
        return "redirect:/items/lost";
    }

    @PostMapping("/items/{id}")
    public String update(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String place,
            @RequestParam(required = false) MultipartFile image,
            @RequestParam LocalDate date,
            @RequestParam Long locationId,
            @RequestParam String phoneNumber

    ){
        itemService.update(id,title,description,place,image,date,locationId,phoneNumber);
        return "redirect:/items/lost";
    }



    @PostMapping("/items/found/{id}")
    public String found(@PathVariable Long id){
        itemService.found(id);
        return "redirect:/items/details/"+id;
    }
}
