package com.example.firstrestservice.p1;

import java.util.List;
import java.util.Optional;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.firstrestservice.entities.TransanctionEntity;




@Component("c1controller")
@RestController
@RequestMapping("/c1")
public class Mcontroller {
	
	private static final Logger log = Logger.getLogger(Mcontroller.class);
	
	@Autowired
	private com.example.firstrestservice.dao.TransanctionDAO dao;
	
	@GetMapping("/e1")
	public ResponseEntity<String> f11(){
		log.info("User accessed /c1/e1");
		 return ResponseEntity.ok("Hello from transanction service");

	}
	
    @GetMapping("/display")
    public List<com.example.firstrestservice.entities.TransanctionEntity> f2() {
    	log.info("User accessed /c1/display");
        return dao.findAll();
    }
    
    @PostMapping("/add")
    public ResponseEntity<String> f3(@RequestBody TransanctionEntity ob){

    	
    	try {
            TransanctionEntity saved = dao.save(ob);
            
            
            log.info(
            	    "date=" + saved.getDate()
            	  + " | amount=" + saved.getAmount()
            	  + " | transaction=SUCCESS"
            	);

            return ResponseEntity.ok("Transaction successfull");
		} catch (Exception e) {
			// TODO: handle exception
			log.error(
				    "date=" + ob.getDate()
				  + " | amount=" + ob.getAmount()
				  + " | transaction=FAILED",
				    e
				);
		}
    	
    	return ResponseEntity.ok("Transaction unsuccessfull");

    }
	


	
}
