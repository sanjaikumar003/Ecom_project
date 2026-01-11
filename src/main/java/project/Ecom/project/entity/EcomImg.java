package project.Ecom.project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EcomImg {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String url;
    private String publicid;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Ecom ecom;


    public EcomImg(String fileName, Ecom ecom) {
        this.publicid = fileName;
        this.url = "/images/" + fileName;
        this.ecom = ecom;
    }
}



