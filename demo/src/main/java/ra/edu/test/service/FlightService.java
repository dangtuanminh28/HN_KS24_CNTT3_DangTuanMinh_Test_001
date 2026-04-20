package ra.edu.test.service;

import org.springframework.stereotype.Service;
import ra.edu.test.model.Flight;
import java.util.ArrayList;
import java.util.List;

@Service
public class FlightService {
    private List<Flight> flightList = new ArrayList<>();

    public List<Flight> findAll() {
        return flightList;
    }

    public void add(Flight flight) {
        flightList.add(flight);
    }

    public void delete(Long id) {
        flightList.removeIf(f -> f.getId().equals(id));
    }
}