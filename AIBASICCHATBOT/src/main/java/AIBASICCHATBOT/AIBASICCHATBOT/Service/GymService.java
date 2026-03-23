package AIBASICCHATBOT.AIBASICCHATBOT.Service;

import AIBASICCHATBOT.AIBASICCHATBOT.Dto.GymRequest;
import AIBASICCHATBOT.AIBASICCHATBOT.Entity.Gym;
import AIBASICCHATBOT.AIBASICCHATBOT.Repository.GymRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class GymService {
    @Autowired
    private GymRepository gymRepository;

    public String processMessage(String message) {

        message = message.toLowerCase();

        // Greeting check (fixed)
        if (message.matches(".*\\b(hi|hello)\\b.*")) {
            return "Hello! How Can I Help You";
        }

        if (message.contains("gym")) {

            String area = extractArea(message);
            Double price = extractPrice(message);

            if (area == null || price == 0) {
                return "Please provide area and price";
            }

            var gyms = gymRepository
                    .findByAreaIgnoreCaseAndPriceLessThanEqual(area, price);

            if (gyms.isEmpty()) {
                return "No Gyms Found";
            }

            StringBuilder res = new StringBuilder("Available Gyms:\n");

            gyms.forEach(g ->
                    res.append(g.getName())
                            .append(" - ₹")
                            .append(g.getPrice())
                            .append("\n"));

            return res.toString();
        }

        return "Sorry, I don't understand";
    }
    public String extractArea(String message){

        if(message.contains("marathahalli")) return "Marathahalli";
        if(message.contains("whitefield")) return "Whitefield";
        if(message.contains("indiranagar")) return "Indiranagar";
        if(message.contains("majestic")) return "Majestic";

        return null;
    }
    public Double extractPrice(String message){
        Pattern pat=Pattern.compile("\\d+");
        Matcher m=pat.matcher(message);
        if(m.find()){
            return Double.parseDouble(m.group());
        }
        return 0.0;

    }
    public Gym createGym(GymRequest request) {

        Gym gym = new Gym();
        gym.setName(request.getName());
        gym.setArea(request.getArea());
        gym.setPrice(request.getPrice());

        return gymRepository.save(gym);
    }
}
