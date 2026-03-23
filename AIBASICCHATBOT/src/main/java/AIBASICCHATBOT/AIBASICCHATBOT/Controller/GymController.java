package AIBASICCHATBOT.AIBASICCHATBOT.Controller;

import AIBASICCHATBOT.AIBASICCHATBOT.Dto.ChatRequest;
import AIBASICCHATBOT.AIBASICCHATBOT.Dto.GymRequest;
import AIBASICCHATBOT.AIBASICCHATBOT.Entity.Gym;
import AIBASICCHATBOT.AIBASICCHATBOT.Service.GymService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gym")
public class GymController {
    @Autowired
    private GymService gymService;
@PostMapping("/chat")
    public String gett(@RequestBody ChatRequest chatRequest){
        return gymService.processMessage(chatRequest.getMessage());
    }
    @PostMapping("/create")
    public ResponseEntity<Gym> createGym(@RequestBody GymRequest request) {

        Gym savedGym = gymService.createGym(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedGym);
    }
}
