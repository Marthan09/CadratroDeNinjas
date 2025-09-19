package marthan.com.controller;

import marthan.com.domain.Anime;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("anime")
public class AnimeController {
    @GetMapping(path = "list")
    List<Anime> list(){
      return List.of(new Anime("DBZ"), new Anime("Beserke"));
    };
}
