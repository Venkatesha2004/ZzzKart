package com.digital.app.admincontrollers;

import com.digital.app.adminservices.AdminBusinessServiceContract;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/business")
@CrossOrigin(
		  origins = "http://localhost:5173",
		  allowCredentials = "true"
		)
public class AdminBusinessController {

   private final AdminBusinessServiceContract businessService;
   
public AdminBusinessController(AdminBusinessServiceContract businessService) {
	super();
	this.businessService = businessService;
}
@GetMapping("/monthly")
public ResponseEntity<?> getMonthlyBusiness(@RequestParam int month,@RequestParam int year){
	try {
		Map<String,Object> businessReport=businessService.calculateMonthlyBusiness(month, year);
		return ResponseEntity.status(HttpStatus.OK).body(businessReport);
	}
	catch(IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
	}
}
@GetMapping("/daily")
public ResponseEntity<?> getDailyBusiness(@RequestParam String date){
	try {
		LocalDate localdate=LocalDate.parse(date);
		Map<String,Object> businessReport=businessService.calculateDailyBusiness(localdate);
		return ResponseEntity.status(HttpStatus.OK).body(businessReport);
	}
	catch(IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
	}
}
@GetMapping("/yearly")
public ResponseEntity<?> getYearlyBusiness(@RequestParam int year){
	try {
		Map<String,Object> businessReport=businessService.calculateYearlyBusiness(year);
		return ResponseEntity.status(HttpStatus.OK).body(businessReport);
	}
	catch(IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
	}
}
@GetMapping("/overall")
public ResponseEntity<?> getOverAllBusiness(){
	try{
		Map<String,Object> businessReport=businessService.calculateOverallBusiness();
		return ResponseEntity.status(HttpStatus.OK).body(businessReport);
	}
	catch(IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
		}
}
}
