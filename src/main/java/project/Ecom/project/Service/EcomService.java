package project.Ecom.project.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import project.Ecom.project.Dto.EcomDto;
import project.Ecom.project.Dto.EcomImageDto;
import project.Ecom.project.Dto.EcomReviewDto;
import project.Ecom.project.Repository.EcomRepository;
import project.Ecom.project.Repository.EcomReviewRepository;
import project.Ecom.project.Spec.EcomSpecification;
import project.Ecom.project.entity.Ecom;
import org.springframework.data.domain.Pageable;
import project.Ecom.project.entity.EcomReview;

import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;



@Service
public class EcomService {
    @Autowired
    private EcomRepository ecomRepository;
    @Autowired
    private EcomSpecification ecomSpecification;
    @Autowired
    private EcomReviewRepository ecomReviewRepository;
//    public EcomService(EcomRepository ecomRepository,EcomSpecification ecomSpecification,EcomReviewRepository ecomReviewRepository) {
//        this.ecomRepository = ecomRepository;
//        this.ecomSpecification=ecomSpecification;
//        this.ecomReviewRepository=ecomReviewRepository;
//    }
    public Map<String,Object> getAllProducts(int page, int size){
        Pageable pageable= PageRequest.of(page,size);
        Page<Ecom> details=ecomRepository.findAll(pageable);
        List<EcomDto>ecomDto=details.getContent().stream().map(this ::convertToDto).collect(Collectors.toList());
        Map<String,Object> response=new HashMap<>();
        response.put("details",ecomDto);
        response.put("totalDetails",details.getTotalElements());
        return response;
    }
    public EcomDto convertToDto(Ecom ecom) {

        EcomDto dto = new EcomDto();

        dto.setId(ecom.getId());
        dto.setName(ecom.getName());
        dto.setBuiyerName(ecom.getBuiyerName());
        dto.setSellerName(ecom.getSellerName());
        dto.setPrice(ecom.getPrice());
        dto.setRatings(ecom.getRatings());
        dto.setDescription(ecom.getDescription());
        dto.setCategory(ecom.getCategory());
        dto.setQuality(ecom.getQuality());

        List<EcomReviewDto> reviewDtos= ecom.getReviews().stream().map(review ->{
            EcomReviewDto reviewDto=new EcomReviewDto();
            reviewDto.setId(review.getId());
            reviewDto.setComments(review.getComments());
            reviewDto.setRating(review.getRating());
            return reviewDto;
        }).collect(Collectors.toList()) ;
        dto.setReviews(reviewDtos);

        List<EcomImageDto> imageDtos= ecom.getImages().stream().map(image ->{
            EcomImageDto imageDto=new EcomImageDto(image.getUrl());
            return imageDto;
        }).collect(Collectors.toList()) ;
        dto.setImages(imageDtos);
        return dto;
    }

    public Ecom getEcomById(Long id){
        return ecomRepository.findById(id).orElseThrow(()-> new RuntimeException(" Not Found id"+id));
    }
    public List<Ecom> SearchDetails(String category, String brand, Double minPrice, Double maxPrice){
        Specification<Ecom> spec=Specification.where(ecomSpecification.hasCategory(category)
                .and(ecomSpecification.priceBetween(minPrice,maxPrice))
                .and(ecomSpecification.brandName(brand)));
        return ecomRepository.findAll(spec);
    }
    public void addReview(EcomReviewDto reviewDto) {
        Ecom ecom = ecomRepository.findById(reviewDto.getId())
                .orElseThrow(() -> new RuntimeException("Not Found"));

        EcomReview review = new EcomReview();
        review.setComments(reviewDto.getComments());
        review.setRating(reviewDto.getRating());
        review.setEcom(ecom);

        ecomReviewRepository.save(review);
    }
}