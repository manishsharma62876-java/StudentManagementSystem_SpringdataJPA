
package com.nt.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


import com.nt.entity.Tourist;
import com.nt.service.ITouristMgmtService;

//@RestControllers
@Controller
@ResponseBody
@RequestMapping("/tourist")
public class TouristOperationsController {

	@Autowired
	private ITouristMgmtService service;

	@PostMapping("/insert")
	public ResponseEntity<String> enrollTourist(@RequestBody Tourist tourist) {
		try {
			String resultMsg = service.registerTourist(tourist);
			return new ResponseEntity<String>(resultMsg, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<String>("Proble in tourist enrollment...", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping("/showAllData")
	public ResponseEntity<?> showAllData()
	{
		try {
			List<Tourist> list=(List<Tourist>) service.feachAllData();
			return new ResponseEntity<List<Tourist>>(list,HttpStatus.OK);
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>("Something wrong in feaching time ",HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
}
	@GetMapping("/byId/{tId}")
	public ResponseEntity<?>  showTouristById( @PathVariable ("tId")  Integer id )
	{
		try {
			Tourist tourist=service.findById(id);
			return new ResponseEntity<Tourist> (tourist,HttpStatus.OK);
			
		}
		catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Tourist>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}	
		@DeleteMapping("/deleteById/{tId}")
		public ResponseEntity<?>  deleteTouristById( @PathVariable ("tId")  Integer id )
		{
			try {
				String tourist=service.removeById(id);
				return new ResponseEntity<String> (tourist,HttpStatus.OK);
				
			}
			catch (Exception e) {
				e.printStackTrace();
				return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
			}
		
	}
		@PutMapping("/modify")
		public ResponseEntity<String> modifyTourist(@RequestBody Tourist tourist) {
			try {
				String resultMsg = service.updateTouristDetails(tourist);
				return new ResponseEntity<String>(resultMsg, HttpStatus.CREATED);
			} catch (Exception e) {
				return new ResponseEntity<String>("Problem in tourist updation may be tpourist id not found....", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		}
		
		
		
}