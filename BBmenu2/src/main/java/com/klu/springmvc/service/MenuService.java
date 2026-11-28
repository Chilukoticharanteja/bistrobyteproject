package com.klu.springmvc.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.springmvc.model.Menu;
import com.klu.springmvc.repo.MenuRepository;

@Service
public class MenuService {

    @Autowired
    MenuRepository repo;

    // Add Menu Item
    public Object addMenuService(Menu m1) {

        Map<String, Object> response = new HashMap<>();

        try {

            repo.save(m1);

            response.put("code", 200);
            response.put("message", "Menu Item Added Successfully");

            return response;
        }
        catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // Get All Menu Items
    public Object getAllMenuService() {

        Map<String, Object> response = new HashMap<>();

        try {

            response.put("code", 200);
            response.put("message", "Menu Items Fetched Successfully");
            response.put("data", repo.findAll());

            return response;
        }
        catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // Get Menu Item By ID
    public Object getMenuByIdService(Long id) {

        Map<String, Object> response = new HashMap<>();

        try {

            Menu menu = repo.findById(id).orElse(null);

            if (menu != null) {

                response.put("code", 200);
                response.put("message", "Menu Item Found");
                response.put("data", menu);

            }
            else {

                response.put("code", 404);
                response.put("message", "Menu Item Not Found");
            }

            return response;
        }
        catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // Update Menu Item
    public Object updateMenuService(Long id, Menu m1) {

        Map<String, Object> response = new HashMap<>();

        try {

            Menu menu = repo.findById(id).orElse(null);

            if (menu != null) {

                menu.setItemname(m1.getItemname());
                menu.setCategory(m1.getCategory());
                menu.setPrice(m1.getPrice());
                menu.setDescription(m1.getDescription());

                repo.save(menu);

                response.put("code", 200);
                response.put("message", "Menu Item Updated Successfully");

            }
            else {

                response.put("code", 404);
                response.put("message", "Menu Item Not Found");
            }

            return response;
        }
        catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // Delete Menu Item
    public Object deleteMenuService(Long id) {

        Map<String, Object> response = new HashMap<>();

        try {

            Menu menu = repo.findById(id).orElse(null);

            if (menu != null) {

                repo.deleteById(id);

                response.put("code", 200);
                response.put("message", "Menu Item Deleted Successfully");

            }
            else {

                response.put("code", 404);
                response.put("message", "Menu Item Not Found");
            }

            return response;
        }
        catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }
}