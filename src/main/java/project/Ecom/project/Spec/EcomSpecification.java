package project.Ecom.project.Spec;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import project.Ecom.project.entity.Ecom;
@Component
public class EcomSpecification {
    public static Specification<Ecom> hasCategory(String category){
        return (root,querry,cb)->
                category == null ? null : cb.equal(root.get("category"),category);
    }

    public static Specification<Ecom> priceBetween(Double minprice ,Double maxprice){
        return (root,querry,cb)-> {
            if (minprice == null && maxprice == null) return null;
            if (minprice == null) return cb.lessThanOrEqualTo(root.get("price"), maxprice);
            if (maxprice == null) return cb.greaterThanOrEqualTo(root.get("price"), minprice);
            return cb.between(root.get("price"),minprice,maxprice);
        };
    }
    public static Specification<Ecom> brandName(String brand){
        return(root,querry,cb)->
                brand==null ? null : cb.equal(root.get("brand"),brand);
    }
}
