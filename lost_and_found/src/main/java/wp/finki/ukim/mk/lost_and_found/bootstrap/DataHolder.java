package wp.finki.ukim.mk.lost_and_found.bootstrap;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import wp.finki.ukim.mk.lost_and_found.model.Location;
import wp.finki.ukim.mk.lost_and_found.repository.LocationRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
@AllArgsConstructor
public class DataHolder {
    public static List<Location> locations=null;

    private final LocationRepository locationRepository;
    @PostConstruct
    public void init(){
        if (locationRepository.findAll().isEmpty()){
            locations=new ArrayList<>();
            locations.add(new Location("Аеродром"));
            locations.add(new Location("Арачиново"));
            locations.add(new Location("Берово"));
            locations.add(new Location("Битола"));
            locations.add(new Location("Богданци"));
            locations.add(new Location("Боговиње"));
            locations.add(new Location("Босилово"));
            locations.add(new Location("Брвеница"));
            locations.add(new Location("Бутел"));
            locations.add(new Location("Валандово"));
            locations.add(new Location("Василево"));
            locations.add(new Location("Вевчани"));
            locations.add(new Location("Велес"));
            locations.add(new Location("Виница"));
            locations.add(new Location("Врапчиште"));
            locations.add(new Location("Гази Баба"));
            locations.add(new Location("Гевгелија"));
            locations.add(new Location("Гостивар"));
            locations.add(new Location("Градско"));
            locations.add(new Location("Дебар"));
            locations.add(new Location("Дебарца"));
            locations.add(new Location("Демир Капија"));
            locations.add(new Location("Демир Хисар"));
            locations.add(new Location("Дојран"));
            locations.add(new Location("Долнени"));
            locations.add(new Location("Другово"));
            locations.add(new Location("Желино"));
            locations.add(new Location("Зелениково"));
            locations.add(new Location("Зровци"));
            locations.add(new Location("Илинден"));
            locations.add(new Location("Кавадарци"));
            locations.add(new Location("Карбици"));
            locations.add(new Location("Карпош"));
            locations.add(new Location("Кисела Вода"));
            locations.add(new Location("Кичево"));
            locations.add(new Location("Конче"));
            locations.add(new Location("Кочани"));
            locations.add(new Location("Кратово"));
            locations.add(new Location("Крива Паланка"));
            locations.add(new Location("Кривогаштани"));
            locations.add(new Location("Крушево"));
            locations.add(new Location("Куманово"));
            locations.add(new Location("Липково"));
            locations.add(new Location("Лозово"));
            locations.add(new Location("Македонска Каменица"));
            locations.add(new Location("Македонски Брод"));
            locations.add(new Location("Маврово и Ростуше"));
            locations.add(new Location("Могила"));
            locations.add(new Location("Неготино"));
            locations.add(new Location("Новаци"));
            locations.add(new Location("Охрид"));
            locations.add(new Location("Петровец"));
            locations.add(new Location("Пехчево"));
            locations.add(new Location("Пласница"));
            locations.add(new Location("Прилеп"));
            locations.add(new Location("Пробиштип"));
            locations.add(new Location("Радовиш"));
            locations.add(new Location("Ранковце"));
            locations.add(new Location("Ресен"));
            locations.add(new Location("Росоман"));
            locations.add(new Location("Сарај"));
            locations.add(new Location("Свети Николе"));
            locations.add(new Location("Сопиште"));
            locations.add(new Location("Старо Нагоричане"));
            locations.add(new Location("Струга"));
            locations.add(new Location("Студеничани"));
            locations.add(new Location("Теарце"));
            locations.add(new Location("Тетово"));
            locations.add(new Location("Центар"));
            locations.add(new Location("Центар Жупа"));
            locations.add(new Location("Чаир"));
            locations.add(new Location("Чашка"));
            locations.add(new Location("Чешиново-Облешево"));
            locations.add(new Location("Чучер-Сандево"));
            locations.add(new Location("Штип"));
            locations.add(new Location("Шуто Оризари"));
            locationRepository.saveAll(locations);
        }
    }
}

