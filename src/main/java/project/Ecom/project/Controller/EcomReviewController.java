package project.Ecom.project.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.Ecom.project.Dto.EcomReviewDto;
import project.Ecom.project.Service.EcomService;
import project.Ecom.project.entity.EcomReview;

@RestController
@RequestMapping("/api/ecom/review")
public class EcomReviewController {
    @Autowired
    private EcomService ecomService;
    @PostMapping
    public ResponseEntity<?> addReview(@RequestBody  @Valid EcomReviewDto reviewDto){
     ecomService.addReview(reviewDto);
     return ResponseEntity.status(HttpStatus.CREATED).body("Review added");

    }
}
