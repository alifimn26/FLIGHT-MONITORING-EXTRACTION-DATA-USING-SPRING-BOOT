package my.uum.groupproject_thread_masters.controller;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.service.FlightService;
import my.uum.groupproject_thread_masters.service.ExtractionMetricsService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final FlightService flightService;
    private final ExtractionMetricsService metricsService;

    private void addMetricsToModel(Model model) {
        var metrics = metricsService.getAllMetrics();
        model.addAttribute("metrics", metrics);
        model.addAttribute("totalTime", metricsService.getTotalExtractionTime());

        // Calculate total records
        int totalRecords = metrics.values().stream()
                .mapToInt(metric -> metric.getRecordsExtracted())
                .sum();
        model.addAttribute("totalRecords", totalRecords);
    }

    @GetMapping("/updated-flights")
    public String updatedFlights(
            @RequestParam(defaultValue = "0") int page,
            Model model) {
        // Add metrics to model
        addMetricsToModel(model);

        try {
            // Get flights updated in the last 24 hours
            LocalDateTime since = LocalDateTime.now().minusHours(24);
            Page<Flight> flights = flightService.getUpdatedFlights(since, PageRequest.of(page, 10));
            model.addAttribute("flights", flights);
            model.addAttribute("searchType", "updated");
            model.addAttribute("currentTime", LocalDateTime.now());
        } catch (Exception e) {
            model.addAttribute("error", "Error fetching updated flights: " + e.getMessage());
            model.addAttribute("flights", null);
        }
        return "index";
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String carrier,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        // Add metrics to model
        addMetricsToModel(model);

        // For single flight details
        if (id != null) {
            try {
                Flight flight = flightService.getFlightById(id);
                Page<Flight> flightPage = new org.springframework.data.domain.PageImpl<>(
                        java.util.Arrays.asList(flight),
                        PageRequest.of(0, 1),
                        1);
                model.addAttribute("flights", flightPage);
                model.addAttribute("searchType", "id");
            } catch (RuntimeException e) {
                model.addAttribute("error", "Flight not found with ID: " + id);
                model.addAttribute("flights", null);
            }
            return "index";
        }

        // For flights by carrier
        if (carrier != null && !carrier.isEmpty()) {
            Page<Flight> flights = flightService.getFlightsByCarrier(carrier, PageRequest.of(page, 10));
            model.addAttribute("flights", flights);
            model.addAttribute("currentCarrier", carrier);
            model.addAttribute("searchType", "carrier");
            return "index";
        }

        // Default: show all flights
        Page<Flight> flights = flightService.getAllFlights(PageRequest.of(page, 10));
        model.addAttribute("flights", flights);
        model.addAttribute("searchType", "all");
        return "index";
    }
}