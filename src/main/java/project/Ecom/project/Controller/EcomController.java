package project.Ecom.project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.Ecom.project.Service.EcomService;
import project.Ecom.project.entity.Ecom;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ecom")
public class EcomController {
@Autowired
 private EcomService ecomService;
@GetMapping
    public Map<String,Object>getAllproducts(@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size){

        return ecomService.getAllProducts(page,size);

    }
    @GetMapping("/{id}")
    public Ecom getEcomById(@PathVariable Long id){
    return ecomService.getEcomById(id);
    }
    @GetMapping("/search")
    public List<Ecom> SearchDetials(@RequestParam(required = false) String category,@RequestParam (required = false)String brand,@RequestParam (required = false)Double minprice,@RequestParam(required = false) Double maxprice){
     return ecomService.SearchDetails(category,brand,minprice,maxprice);

    }


}
