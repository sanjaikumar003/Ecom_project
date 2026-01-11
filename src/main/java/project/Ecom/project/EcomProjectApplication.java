package project.Ecom.project;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;


@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class EcomProjectApplication {

	public static void main(String[] args) {
        Dotenv dotenv= Dotenv.configure().directory("./").ignoreIfMalformed().ignoreIfMissing().load();
                if(dotenv.get("DB_URl")!=null){
                    System.setProperty("DB_URL",dotenv.get("DB_URL"));
                }
        if(dotenv.get("DB_username")!=null){
            System.setProperty("DB_username",dotenv.get("DB_username"));
        }
        if(dotenv.get("DB_password")!=null){
            System.setProperty("DB_password",dotenv.get("DB_password"));
        }
		SpringApplication.run(EcomProjectApplication.class, args);
	}

}
