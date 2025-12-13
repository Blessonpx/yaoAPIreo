package com.yaoreo.blogApis.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

	@Autowired
	private LeetRepository lRepo;
	
	@GetMapping("/managed/apis/recipe")
    public String getRecipe() {
        return "{ \"title\": \"Chocolate Chip Not So Cookies\", \"ingredients\": [\"flour\", \"sugar\", \"chocolate chips\", \"butter\", \"eggs\"], \"instructions\": \"Mix ingredients, bake at 350°F for 12 minutes.\" }";
    }

	@GetMapping("/managed/apis/getLeetsQuestions")
	public List<Optional<LeetQuestion>> getLeetList(){
		return lRepo.findAll();
	}
}
