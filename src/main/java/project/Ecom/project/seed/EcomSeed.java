package project.Ecom.project.seed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import project.Ecom.project.Repository.EcomRepository;
import project.Ecom.project.entity.Ecom;

import java.util.List;

@Component
public class EcomSeed implements CommandLineRunner {
    @Autowired
    private EcomRepository ecomRepository;



    @Override
    public void run(String... args) throws Exception {
        if(ecomRepository.count()==0){
            List<Ecom> demoproduct= List.of(new Ecom(null,"Nord 4","OnePlus","Sanjai","Amazon",30000,4.9,"Best phone for all purpose","Phone","good",List.of("1.jpg"),null),
                    new Ecom(null, "iPhone 15", "Apple", "Prasanth", "Flipkart", 80000, 4.7, "Premium iOS phone","Phone", "Premium", List.of("2.jpg"), null),
                    new Ecom(null, "Samsung Galaxy S24", "Samsung", "Ashwanth", "Samsung Store", 72000, 4.6, "Latest Samsung flagship phone","Phone", "Excellent", List.of("3.jpg"), null),
                    new Ecom(null, "Macbook pro", "Apple", "Prasanna", "Amazon", 65000, 4.8, "Fast and smooth Android flagship","Laptop","Very Good", List.of("4.jpg"), null),
                    new Ecom(null, "Google Pixel 8", "Google", "Pooja", "Flipkart", 68000, 4.5, "Best camera Android phone","Phone", "Premium", List.of("5.jpg"), null),
                    new Ecom(null, "Xiaomi 14 Pro", "Xiaomi", "Sami", "Mi Store", 55000, 4.4, "High performance at affordable price","Phone","Good", List.of("6.jpg"), null),
                    new Ecom(null, "Tab", "Realme", "aadith", "Realme Store", 35000, 4.3, "Powerful mid-range smartphone","Tablet", "Good", List.of("7.jpg"), null)
                    );
            ecomRepository.saveAll(demoproduct);
            System.out.println("EcomSeed");
    }
        else{
            System.out.println("product Already Exist");
        }
}
}
