package project.Ecom.project.Dto;


import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;
import project.Ecom.project.entity.EcomImg;
import project.Ecom.project.entity.EcomReview;

import java.util.List;
@NoArgsConstructor
@AllArgsConstructor
@Data

public class EcomDto {

       private Long id;
        private  String name;
        private String brand;
        private String buiyerName;
        private String sellerName;
        private Integer price;
        private Double ratings=0.0;
        private String description;
        private String category;
        private String quality;
        //private List<EcomImg> images;
        private List<EcomReviewDto> reviews;
        private List<EcomImageDto>images;



    }


