package ca.tetervak.flowerdataservice.controller;

import ca.tetervak.flowerdataservice.data.jpa.Flower;
import ca.tetervak.flowerdataservice.data.jpa.FlowerDataRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/flowers")
public class FlowersController {

    private final FlowerDataRepository flowerRepository;

    public FlowersController(FlowerDataRepository flowerRepository) {
        this.flowerRepository = flowerRepository;
    }

    @GetMapping
    public List<Flower> getAllFlowers() {
        log.trace("getAllFlowers() is called");
        return  flowerRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flower> getFlowerById(@PathVariable String id) throws NoResourceFoundException {
        log.trace("getFlowerById() is called with id={}", id);
        return flowerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new NoResourceFoundException(HttpMethod.GET, null, "/api/cities/" + id));
    }

}
