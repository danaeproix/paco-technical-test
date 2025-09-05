package technical.test.renderer.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import reactor.core.publisher.Mono;
import technical.test.renderer.facades.FlightFacade;
import technical.test.renderer.viewmodels.FlightViewModel;

@Controller
@RequiredArgsConstructor
public class AdminController {

    private final FlightFacade flightFacade;

    @GetMapping("/admin/flights")
    public String getAdminFlightsPage(Model model) {
        model.addAttribute("flight", new FlightViewModel());
        return "pages/admin-flights";
    }

    @PostMapping("/admin/flights")
    public Mono<String> createFlight(Model model, FlightViewModel flight) {
        return flightFacade.createFlight(flight)
                .thenReturn("redirect:/admin/flights");
    }
}

