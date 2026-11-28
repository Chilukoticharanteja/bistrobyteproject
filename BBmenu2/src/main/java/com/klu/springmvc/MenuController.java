package com.klu.springmvc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.springmvc.model.Menu;
import com.klu.springmvc.service.MenuService;

@RestController
@RequestMapping("/menu")

public class MenuController {
	
	@Autowired
    MenuService service;

	@GetMapping("/mul")
    public String add(@RequestParam("a") int a, @RequestParam("b") int b) 
    {
        int result = a * b;
        return "MS 2.1 - Multiplication = " + result;
    }
	 @PostMapping("/add")
	    public Object addMenu(@RequestBody Menu m1) {
	        return service.addMenuService(m1);
	    }

	    @GetMapping("/all")
	    public Object getAllMenu() {
	        return service.getAllMenuService();
	    }

	    @GetMapping("/{id}")
	    public Object getMenuById(@PathVariable Long id) {
	        return service.getMenuByIdService(id);
	    }

	    @PutMapping("/update/{id}")
	    public Object updateMenu(@PathVariable Long id,
	                             @RequestBody Menu m1) {
	        return service.updateMenuService(id, m1);
	    }

	    @DeleteMapping("/delete/{id}")
	    public Object deleteMenu(@PathVariable Long id) {
	        return service.deleteMenuService(id);
	    }


}
